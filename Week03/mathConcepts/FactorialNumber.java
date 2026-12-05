package Week03.mathConcepts;

import java.util.Scanner;

public class FactorialNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int fact = 1;
        while (n > 0) {
            fact *= n;
            n--;
        }
        System.out.println(fact);
    }
}
    /*
    class Solution {
        int factorial(int n) {
            // code here
            if(n==1) return 1;
            return n * factorial(n-1);
        }
        or
        class Solution {
        int fact=1, n =5 ;
        for(int i=1;i<=n;i++){
          fact = fact * i;
        }
        System.out.println(fact);
        }
    }*/