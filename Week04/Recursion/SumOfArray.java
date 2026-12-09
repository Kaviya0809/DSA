package Week04.Recursion;

import java.util.Scanner;

public class SumOfArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        System.out.println(sumArray(arr, n, 0));
    }
    static int sumArray(int arr[], int n, int i) {
        if(i>=n){
            return 0;
        }
        return arr[i] + sumArray(arr, n, i+1);
    }
}
