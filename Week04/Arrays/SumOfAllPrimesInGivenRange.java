package Week04.Arrays;
/*
Given a range [L, R]. The task is to find the sum of all the prime numbers in the given range from L to R both inclusive.
Examples:
Input : L = 10, R = 20
Output : Sum = 60
Prime numbers between [10, 20] are:
11, 13, 17, 19
Note: Use sieve of eratosthenes to solve the problem
 */
import java.util.Scanner;

public class SumOfAllPrimesInGivenRange {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int l = in.nextInt();
        int r = in.nextInt();
        int n = Math.max(l,r);
        boolean[] prime = new boolean[n+1];
        for(int i=0; i<=n; i++){
            prime[i] = true;
        }

        for(int i = 2; i*i <= n; i++){
            if(prime[i]){
                for(int j=i*i; j<=n; j+=i){
                    prime[j] = false;
                }
            }
        }
        int sum = 0;
        for(int i=l; i<=n;i++){
            if(prime[i]){
               sum+=i;
            }
        }
        System.out.println(sum);
    }
}
