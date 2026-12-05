package Week03.mathConcepts;

/*
Given three distinct numbers a, b and c. Find the number with a value in the middle (Try to do it with minimum comparisons).
Examples :
Input: a = 978, b = 518, c = 300
Output: 518
 */

import java.util.Scanner;
/*
Given three distinct numbers a, b and c. Find the number with a value in the middle (Try to do it with minimum comparisons).
Examples :
Input: a = 978, b = 518, c = 300
Output: 518
Explanation: Since 518>300 and 518<978, so 518 is the middle element.
 */
public class MiddleNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a = sc.nextInt();
        int b = sc.nextInt();
        int c = sc.nextInt();
        if((a>b && a<c) || (a>c && a<b)){
            System.out.println(a);
        }
        else if((b>a && b<c) || (b>c && b<a)){
            System.out.println(b);
        }
        else{
            System.out.println(c);
        }
    }
}
/*
class Solution {
    int middle(int a, int b, int c) {
        // code here
        if(a>b && a>c){
            return b>c ? b : c;
        }
        else if(b>a && b>c){
            return a>c ? a: c;
        }
        else{
            return a>b ? a:b;
        }
    }
}
 */