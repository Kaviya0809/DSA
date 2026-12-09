package Week04.Recursion;
/*
Write a recursive algorithm to find the count of digits in a number.
Example:
Input: 353445
Output: 6
Example 2 :
Input: 53543
Output: 5
 */
import java.util.Scanner;

public class CountDigitsOfNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(countDigits(n));
    }

    static int countDigits(int n) {
        if(n==0){
            return 0;
        }
        return 1 + countDigits(n/10);
    }
}
