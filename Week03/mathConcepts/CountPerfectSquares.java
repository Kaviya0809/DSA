package Week03.mathConcepts;

import java.util.Scanner;

public class CountPerfectSquares {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int c = 0;
        for(int i = 1; i * i < n; i++) {
            c++;
        }
        System.out.println(c);
    }
}
/*
class Solution {
    static int countSquares(int n) {
        return (int)Math.ceil(Math.sqrt(n)) - 1;
    }
}
-----
class Solution {
    static int countSquares(int n) {
        int c = 0;
        for(int i =1; i<=n/2 ;i++){
            if(i*i < n){
                c++;
            }
        }
        return c;
    }
}
 */
