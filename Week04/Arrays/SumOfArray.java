package Week04.Arrays;
/*
Given an integer array arr[], return the sum of all elements of arr.
Examples:
Input: arr[] = [1, 2, 3, 4]
Output: 10
 */
import java.util.ArrayList;
import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for(int i=0; i<n; i++){
            arr[i] = in.nextInt();
        }
        int sum =0;
        for(int i =0; i<arr.length; i++){
            sum += arr[i];
        }
        System.out.println(sum);
    }

    public static class AlternatesInArray {
        public static void main(String[] args) {
            Scanner in = new Scanner(System.in);
            int n = in.nextInt();
            int arr[] = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = in.nextInt();
            }
            ArrayList<Integer> ans = new ArrayList<>();
            for(int i=0; i<arr.length;i+=2){
                ans.add(arr[i]);
            }
            System.out.println(ans);
        }
    }
}
/*
      int sum =0;
      for (int num : arr) {
         sum += num;
   }
 */