package Week03.mathConcepts;
/*
Given a number n, find the n-th term in the series 1, 3, 6, 10, 15, 21...
Examples:
Input  3
Output 6
Input  4
Output  10
 */
import java.util.Scanner;

public class NthTermOfSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i=1; i<=n; i++){
            sum += i;
        }
        System.out.println(sum);
    }
}
