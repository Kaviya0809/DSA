package Week03.mathConcepts;

import java.util.Scanner;

public class TrailingZeroesInFactorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int fact = 1;
        while(n>0){
            fact *= n;
            n--;
        }
        int c = 0;
        while(fact>0){
            int rem = fact%10;
            if(rem == 0) {
                c++;
            }
            fact /= 10;
        }
        System.out.println(c);
    }
}
