package Week02.basicPatterns;

import java.util.Scanner;
/*
Input:
n = 4
Expected output:
4321
321
21
1
 */
public class Pattern7 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for (int i = n; i>0; i--) {
            for (int j = i; j > 0; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
