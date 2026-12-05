package Week03.mathConcepts;
/*
Given an integer n, find the absolute difference between sum of the squares of first n natural numbers and square of sum of first n natural numbers.
Examples:
Input: n = 2
Output: 4
Explanation: abs|(12 + 22) - (1 + 2)2| = 4.
 */
import java.util.Scanner;

public class SquaresDifference {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = (n * (n + 1)) / 2;
        int sqSum = (n * (n + 1) * ((2 * n) + 1)) / 6;
        System.out.println((sum * sum) - sqSum);
        /*int ans = (sum * sum) - sqSum;
        int ans1 = ans > 0 ? ans : ans * -1;
        System.out.println(ans1);
         */
    }
}
