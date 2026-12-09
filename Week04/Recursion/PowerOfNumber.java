package Week04.Recursion;

import java.util.Scanner;

/*
Write a Program to find the power of a number recursively. Take two inputs, number and the power.
Example:
Input: 2 3
Output: 8
Explanation : 2^3 is 8
Example:
Input: 5 2
Output: 25
Explanation: 5^2 is 25
 */
public class PowerOfNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int base = in.nextInt();
        int power = in.nextInt();
        System.out.println(powerNumber(base, power));
    }

    static int powerNumber(int a, int b) {
        if(b==0){
            return 1;
        }
        return a* powerNumber(a,b-1);
    }

}
/*
static int powerNumber(int a, int b, int c) {
        if(c>b){
            return 1;
        }
        return a* powerNumber(a,b,c+1);
    }

 */