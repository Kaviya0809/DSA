package Week03.mathConcepts;
/*
Given two positive integers a and b, find GCD of a and b.
Note: Don't use the inbuilt gcd function
Examples:
Input: a = 20, b = 28
Output: 4
Explanation: GCD of 20 and 28 is 4
 */

import java.util.Scanner;

public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        while(b!=0){
            int t = b;
            b = a%b;
            a = t;
        }
        System.out.println(a);
    }
}

/*
Brute-force
        int c = a>b ? a : b;
        int k = 1;
        for(int i = 1; i<=c; i++){
            if(a%i==0 && b%i==0){
                k = i;
            }
        }
        return k;
 */