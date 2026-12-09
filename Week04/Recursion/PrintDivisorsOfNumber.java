package Week04.Recursion;
/*
Write a program to print the divisors of a number recursively.
Example:
Input: 6
Output: 1 2 3 6
Example:
Input: 12
Output: 1 2 3 4 6 12
 */
import java.util.Scanner;

public class PrintDivisorsOfNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        divisorsOfNumber(n, 1);
    }
    static void divisorsOfNumber(int n, int i) {
        if(i>n){
            return;
        }
        if(n%i == 0) {
            System.out.print(i + " ");
        }
        divisorsOfNumber(n, i+1);
    }
}
