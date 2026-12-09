package Week04.Recursion;
/*
Find the n-th Fibonacci number for a given non-negative integer n.
The Fibonacci sequence is defined as:
F(0) = 0
F(1) = 1
F(n) = F(n - 1) + F(n - 2) for n ≥ 2
Examples :
Input: n = 5
Output: 5
Explanation: The 5th Fibonacci number is 5.
 */
import java.util.Scanner;

public class FibonacciSum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(nthFibonacci(n));
    }
    static int nthFibonacci(int n) {
            // code here
            if(n==0 || n==1) return n;
            return nthFibonacci(n-2) + nthFibonacci(n-1);
        }
    }

