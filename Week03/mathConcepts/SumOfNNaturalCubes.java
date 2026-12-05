package Week03.mathConcepts;
/*
Given an integer n, calculate the sum of series 13 + 23 + 33 + 43 + … till n-th term.
Examples:
Input: n = 5
Output: 225
Explanation: 13 + 23 + 33 + 43 + 53 = 225
 */
import java.util.Scanner;

public class SumOfNNaturalCubes {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = ((n*(n+1)/2) * (n*(n+1)/2));
        System.out.println(sum);
    }
}

/*
Brute-force
class Solution {
    int sumOfSeries(int n) {
        int sum = 0;
        for(int i = 1; i<=n; i++){
            int pro = i*i*i;
            sum += pro;
        }
        return sum;
    }
}
 */
