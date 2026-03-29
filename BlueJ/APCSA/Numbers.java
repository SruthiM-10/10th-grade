package BlueJ.APCSA;

import java.util.*;
import java.io.*;
public class Numbers{
  public static void main(String[] args) throws FileNotFoundException { 
    
    ArrayList<Integer> numbers = new ArrayList<Integer>();
    Scanner input = new Scanner(new File("/Users/sruthi/Downloads/numbers.txt"));
    while (input.hasNextInt()) {
      int n = input.nextInt();
      numbers.add(n);
    }
    System.out.println("All numbers: " + numbers);      //print all the numbers in the list
    System.out.println("Average: " + avgNum(numbers));  //print the average number
    highLow(numbers);                                   // call the method which prints highest and lowest value numbers in the list
    filterEvens(numbers);
    System.out.println("Odd numbers: " + numbers);      // prints the list after removing the elements with even numbers 
  }
  public static double avgNum(ArrayList<Integer> numbers){
      double sum = 0;
      for (int num: numbers) sum += num;
      return sum/numbers.size();
  }
  public static void highLow(ArrayList<Integer> numbers){
      int max = 0, min = Integer.MAX_VALUE;
      for (int num: numbers){
          if (num > max) max = num;
          if (num < min) min = num;
      }
      System.out.println("Highest number in list: " + max);
      System.out.println("Lowest number in list: " + min);
  }
  public static void filterEvens(ArrayList<Integer> numbers){
      for (int i = numbers.size() - 1; i >= 0; i --){
          if (numbers.get(i) % 2 == 0) numbers.remove(i);
      }
  }
}