package BlueJ.APCSA;

public class SelectionSort{
    public static void main(String[] args){
        
        int[] arr = {10, 1, 3, 6, 7, 2, 9, 8, 4, 5};
        System.out.println("Array: [10, 1, 3, 6, 7, 2, 9, 8, 4, 5]");
        
        sort(arr);
        System.out.print("Sorted Array: [" + arr[0]);
        for (int i = 1; i < arr.length; i ++){
            System.out.print(", " + arr[i]);
        }
        System.out.println("]");
    }
    public static void sort(int[] arr){
        for (int i = 0; i < arr.length - 1; i ++){
            int min_index = i;
            for (int j = i + 1; j < arr.length; j ++){
                if (arr[j] < arr[min_index]) min_index = j;
            }
            
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
    }
}