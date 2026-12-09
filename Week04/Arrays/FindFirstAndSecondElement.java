package Week04.Arrays;

import java.util.ArrayList;
import java.util.Scanner;

/*
Given an array, arr[] of integers, your task is to return the smallest and second smallest element in the array. If the smallest and second smallest do not exist, return -1.

Examples:

Input: arr[] = [2, 4, 3, 5, 6]
Output: [2, 3]
Explanation: 2 and 3 are respectively the smallest and second smallest elements in the array.
Input: arr[] = [1, 1, 1]
Output: [-1]
Explanation: Only element is 1 which is smallest, so there is no second smallest element.
 */
public class FindFirstAndSecondElement {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        ArrayList<Integer> ans = new ArrayList<>();
        int s = Integer.MAX_VALUE;
        int ss = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (arr[i] < s) {
                ss = s;
                s = arr[i];
            } else if (arr[i] > s && arr[i] < ss) {
                ss = arr[i];
            }
        }
        if (ss == Integer.MAX_VALUE) {
            ans.add(-1);
        } else {
            ans.add(0, s);
            ans.add(1, ss);
        }
        System.out.println(ans);
    }
}
