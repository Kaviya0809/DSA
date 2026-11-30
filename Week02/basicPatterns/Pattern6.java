package Week02.basicPatterns;

import java.util.Scanner;

/*n = 4
Expected output:
        ****
        ***
        **
        *
 */

public class Pattern6 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        for(int i=0; i<n; i++){
            for(int j=n; j>i; j--){
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
