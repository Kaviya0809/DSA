package Week03.mathConcepts;

import java.util.Scanner;

public class PallindromeNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        if(n<0)
        {
            n= n* -1;
        }
        int a = n;
        int rev = 0;
        while(n>0){
            int rem = n%10;
            rev = (rev * 10) + rem;
            n /=10;
        }
        if(a==rev) {
            System.out.println(true);
        }else{
            System.out.println(false);
        }
    }
}
