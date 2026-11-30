package Week01.set02;

import java.util.Scanner;

public class prob02 {
    //a program to take x and print multiples of x till 1000.
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n1 = in.nextInt();
        int i = 1;
        while(n1 * i <= 1000){
            System.out.println(n1 * i);
            i++;
        }
    }
}
