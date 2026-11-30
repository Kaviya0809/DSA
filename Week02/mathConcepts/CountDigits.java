package Week02.mathConcepts;

import java.util.Scanner;
//a program that gets n as input and print the number of digits in the number
public class CountDigits {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int c = 0;
        while(n>0){
            n /= 10;
            c++;
        }
        System.out.println(c);
    }
}
