package Week01.set01;

import java.util.Scanner;

public class prob1 {
    // a program that takes an integer, then a string, then a char from the user and prints them in the screen.
    public static void main(String[] args){
        Scanner in = new Scanner(System.in);
        int num = in.nextInt();
        String name = in.next();
        char a = in.next().charAt(0);

        System.out.println(num);
        System.out.println(name);
        System.out.println(a);
    }
}
