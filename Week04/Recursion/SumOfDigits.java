package Week04.Recursion;
/*
Write a recursive program to find the sum of digits of a number.
Example:
Input: 342
Output: 9
Example 2:
Input: 34534
Ouput: 19
 */
import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(sumDigits(n));
    }
    static int sumDigits(int n) {
        if(n==0){
            return 0;
        }
        return (n%10 + sumDigits(n/10));
    }
}
