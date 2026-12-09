package Week04.Recursion;
/*Given an positive integer n, print numbers from 1 to n without using loops.
Implement the function printTillN() to print the numbers from 1 to n as space-separated integers.
Examples
Input: n = 5
Output: 1 2 3 4 5
 */
import java.util.Scanner;

public class Print1ToNWithoutLoop {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        printTillN(n);
    }
        static void printTillN(int n) {
            if(n==0){
                return;
            }else{
                printTillN(n-1);
                System.out.print(n+ " ");
            }
        }
}