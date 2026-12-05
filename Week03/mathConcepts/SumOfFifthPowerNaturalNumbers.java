package Week03.mathConcepts;
/*
Given a positive integer n, find the sum of the fifth powers of the first n natural numbers.
Examples:
Input: n = 2
Output: 33
Explanation: The sum is calculated as 15+25=1+32=33.
Input: n = 3
Output: 276
Explanation: The sum is calculated as 15+25+35=1+32+243=276.
 */
import java.util.Scanner;

public class SumOfFifthPowerNaturalNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int ans = (int)((long)n * n * (n + 1) * (n + 1)
                * (2L * n * n + 2L * n - 1) / 12);
        System.out.println(ans);
    }
}
/*
--bruteForce
        int sum = 0;
        for(int i =1; i<=n; i++){
            int pro = i*i*i*i*i;
            sum += pro;
        }
        System.out.println(sum);
 */