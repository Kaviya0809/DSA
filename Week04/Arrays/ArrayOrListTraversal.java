package Week04.Arrays;
/*
Given an array arr[] of size n that contains integers. Print the elements of the array in a single line with a space between them.
Note: Don't add a new line at the end.
Examples:
Input: arr[] = [54, 43, 2, 1, 5]
Output: 54 43 2 1 5
Explanation: Just traverse and print the numbers.
 */

public class ArrayOrListTraversal {
    public static void main(String[] args) {
        int[] arr = {54, 43, 2, 1, 5};
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
