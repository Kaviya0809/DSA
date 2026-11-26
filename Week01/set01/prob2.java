package Week01.set01;

import java.util.Scanner;

public class prob2 {
    //a program to check whether a triangle can be formed with the given values for the angles.
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        int sum = a+b+c;
        if(a>0 && b>0 && c>0 && sum==180){
            System.out.println("Triangle can be formed");
        }else{
            System.out.println("Triangle cannot be formed");
        }
    }
}
