package ACSL;

import java.io.*;
import java.util.*;

public class KingsInTheCorner {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String deck = scan.nextLine();
        System.out.println(playGame(deck));
    }

    public static String playGame(String deck) {
        String[] cards = deck.split(" ");

        ArrayList<String> player1 = new ArrayList<>(), player2 = new ArrayList<>();
        for (int i = 0; i < 14; i ++){
            if (i % 2 == 0) player1.add(cards[i]);
            else player2.add(cards[i]);
        }
        String[] piles = new String[8];
        Arrays.fill(piles, "");
        for (int i = 14; i < 18; i ++){
            int pile_index = (i - 14) * 2;
            piles[pile_index] = cards[i];
        }
        ArrayList<String> draw_pile = new ArrayList<>();
        for (int i = 18; i < cards.length; i ++){
            draw_pile.add(cards[i]);
        }

        int player_num = 1;
        while (player1.size() > 0 && player2.size() > 0){
            if (player_num == 1){
                boolean moved_pile = movePile(piles, player1);
                if (player1.size() == 0) break;
                boolean played_card = playCard(piles, player1);
                if (player1.size() == 0) break;

                if (!moved_pile && !played_card){
                    player1.add(draw_pile.get(0));
                    draw_pile.remove(0);
                }

                player_num = 2;
            }
            else{
                boolean moved_pile = movePile(piles, player2);
                if (player2.size() == 0) break;
                boolean played_card = playCard(piles, player2);
                if (player2.size() == 0) break;

                if (!moved_pile && !played_card){
                    player2.add(draw_pile.get(0));
                    draw_pile.remove(0);
                }

                player_num = 1;
            }
        }

        String output = "";
        if (player1.size() == 0) output += "1";
        else output += "2";
        for (String pile : piles){
            if (pile.length() == 0) output += " E";
            else{
                String topCard = pile.substring(pile.length() - 2, pile.length());
                output += " " + topCard;
            }
        }
        return output;
    }
    public static boolean playCard(String[] piles, ArrayList<String> playerCards){
        int initial_size = playerCards.size();
        for (int card_num = 0; card_num < playerCards.size(); card_num ++){
            String card = playerCards.get(card_num);
            if (card.charAt(0) == 'K'){
                for (int i = 1; i < 8; i += 2){
                    if (piles[i].length() == 0){
                        piles[i] = card;
                        playerCards.remove(card);
                        card_num = -1;
                        break;
                    }
                }
            }
            else{
                for (int i = 0; i < 8; i ++){
                    if (piles[i].length() == 0) continue;
                    String nextTopCard = piles[i].substring(piles[i].length() - 2, piles[i].length());
                    if (checkCards(card, nextTopCard)){
                        piles[i] += " " + card;
                        playerCards.remove(card);
                        card_num = -1;
                        break;
                    }
                }
            }
        }
        if (playerCards.size() < initial_size) return true;
        return false;
    }
    public static boolean movePile(String[] piles, ArrayList<String> playerCards){
        for (int i = 0; i < piles.length; i ++){
            if (piles[i].length() == 0) continue;
            for (int j = 0; j < piles.length; j ++){
                if (i == j || piles[j].length() == 0) continue;
                String currBottomCard = piles[i].substring(0, 2);
                String nextTopCard = piles[j].substring(piles[j].length() - 2, piles[j].length());

                if (checkCards(currBottomCard, nextTopCard)){
                    piles[j] += " " + piles[i];
                    piles[i] = lowestInHand(playerCards);
                    return true;
                }
            }
        }
        return false;
    }

    public static String lowestInHand(ArrayList<String> playerCards){
        int min_rank_val = convertRankToNum(playerCards.get(0).charAt(0) + "");
        int min_rank_index = 0;

        for (int i = 1; i < playerCards.size(); i ++){
            int new_rank_val = convertRankToNum(playerCards.get(i).charAt(0) + "");
            if (new_rank_val < min_rank_val){
                min_rank_val = new_rank_val;
                min_rank_index = i;
            }
        }

        String card = playerCards.get(min_rank_index);
        playerCards.remove(min_rank_index);
        return card;
    }

    public static boolean checkCards(String curr_card, String next_card){
        String suit1 = curr_card.charAt(1) + "", suit2 = next_card.charAt(1) + "";
        if (suit1.equals(suit2)
                || suit1.equals("C") && suit2.equals("S")
                || suit1.equals("S") && suit2.equals("C")
                || suit1.equals("D") && suit2.equals("H")
                || suit1.equals("H") && suit2.equals("D")) return false;

        String rank1 = curr_card.charAt(0) + "", rank2 = next_card.charAt(0) + "";
        if (convertRankToNum(rank1) != convertRankToNum(rank2) - 1) return false;
        return true;
    }

    public static int convertRankToNum(String rank){
        if (rank.charAt(0) <= 57 && 48 <= rank.charAt(0)) return Integer.parseInt(rank);
        if (rank.equals("A")) return 1;
        if (rank.equals("T")) return 10;
        if (rank.equals("J")) return 11;
        if (rank.equals("Q")) return 12;
        return 13;
    }
}
