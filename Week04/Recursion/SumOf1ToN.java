package Week04.Recursion;
/*
Sum of 1 to n.
Input = 4
Output = 10 (1+2+3+4)
 */
import java.util.Scanner;

public class SumOf1ToN {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        System.out.println(sumTillN(n));
    }
    static int sumTillN(int n) {
        if(n==1){
            return 1;
        }else{
            return n + sumTillN(n-1);
        }
    }
}
