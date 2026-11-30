package Week01.set02;

import java.util.Scanner;

public class prob01 {
    //a program which takes two values x and y. Prints x for y number of times.
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n1 = in.nextInt();
        int n2 = in.nextInt();
        for(int i=0; i<n2;i++){
            System.out.println(n1);
        }
    }
}
