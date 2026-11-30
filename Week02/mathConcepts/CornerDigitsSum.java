package Week02.mathConcepts;

import java.util.Scanner;

/*
Given a positive integer n, find the sum of the first and the last digit of n.
Input: n = 12345
Output: 6
*/
public class CornerDigitsSum {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int lastDigit = n%10;
        int frstDigit = n/10;
        while(n>0){
            frstDigit = n%10;
            n /= 10;
        }
        System.out.print(frstDigit + lastDigit);
    }
}
