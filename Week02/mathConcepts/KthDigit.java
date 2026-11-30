package Week02.mathConcepts;

import java.util.Scanner;

/*
Given two numbers a and b, find kth digit from right of ab.
Input: a = 3, b = 3, k = 1
Output: 7
(13 power 7 => 62748517 => k:5 => 4)
*/
public class KthDigit {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int k = in.nextInt();
        long ans = 0;
        long power=(long)Math.pow(a,b);
        for(int i = 0; i<k; i++){
            ans = power % 10;
            power /= 10;
        }
        System.out.println(ans);
    }
}
