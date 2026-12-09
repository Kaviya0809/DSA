package Week04.Arrays;
/*
Given an array arr[]. The task is to find the largest element and return it.
Examples:
Input: arr[] = [1, 8, 7, 56, 90]
Output: 90
 */
import java.util.Scanner;

public class LargestInArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int lar = arr[0];
        for(int i = 1; i<arr.length;i++){
            if(arr[i]>lar){
                lar = arr[i];
            }
        }
        System.out.println(lar);
    }
}
