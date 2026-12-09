package Week04.Recursion;

import java.util.Scanner;

public class ArrayIsSortedOrNot {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        System.out.println(sortedArray(arr, n, 1));
    }

    static boolean sortedArray(int arr[], int n, int i) {
        if (i >= n) {
            return true;
        }
        if (arr[i-1] < arr[i]) {
            return sortedArray(arr, n, i + 1);
        }
        return false;
    }
}
