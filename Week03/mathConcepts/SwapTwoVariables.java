package Week03.mathConcepts;

import java.util.Scanner;

public class SwapTwoVariables {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter input A");
        int a = in.nextInt();
        System.out.println("Enter input B");
        int b = in.nextInt();
        int temp = a;
        a = b;
        b = temp;
        System.out.println("a = "+a+ " b= "+b);
    }
}
