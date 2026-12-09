package Week04.Recursion;

import java.util.Scanner;

public class CountZeroesInNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(countZeroes(n));
    }

    static int countZeroes(int n) {
        if(n==0){
            return 0;
        }
        if(n%10 == 0){
            return 1+ countZeroes(n/10);
        }else {
            return countZeroes(n / 10);
        }
    }
}
/*
static int countZeroes(int n) {
    if (n == 0) return 0;
    return (n % 10 == 0 ? 1 : 0) + countZeroes(n / 10);
}
 */