package Week03.mathConcepts;

import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int num = 2;
        while (num <= n) {
            int c = 0;
            for (int i = num; i >= 1; i--) {
                if (num % i == 0) {
                    c++;
                }
            }
            if (c == 2) {
                System.out.println(num + " ");
            }
            num++;
        }
    }
}

        /* ---descending order of prime -> 5 3 2
        while(n>=2) {
            int c = 0;
            for (int i = n; i >=1 ; i--) {
                if (n % i == 0) {
                    c++;
                }
            }
            if(c==2) {
                System.out.println(n + " ");
            }
            n--;
        }
        */