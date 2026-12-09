package Week04.Arrays;
/*
Given an array arr[], the task is to find whether the arr is palindrome or not.  An array is said to be palindrome if its reverse array matches the original array.
Examples:
Input: arr = [1, 2, 3, 2, 1]
Output: true
 */
import java.util.Scanner;

public class PallindromeArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        for(int i=0; i<n; i++){
            if(arr[i] != arr[n-i-1]){
                System.out.println("false");
            }
        }
        System.out.println("true");
    }
}
