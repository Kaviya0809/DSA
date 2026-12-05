package Week03.mathConcepts;

import java.util.Scanner;

/*
Given a number n, check whether it is a triangular number or not. Return 1 if it is a triangular number, otherwise return 0.
Note: A number is a triangular number if it can be represented in the form of a triangular grid of points, where each row contains as many points as its row number. The first few triangular numbers are 1, 3 (1+2), 6 (1+2+3), 10 (1+2+3+4), and so on.
Examples:
Input: n = 55
Output: 1
Explanation: 55 is a triangular number. It can be represented in 10 rows.
 */
public class TriangularNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        for(int i=1 ;i<=n; i++){
            sum += i;
            if(sum == n){
                System.out.println("1");
            }
        }
    }
}
