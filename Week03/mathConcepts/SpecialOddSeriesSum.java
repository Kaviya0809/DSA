package Week03.mathConcepts;
/*
Special Series => Sum of series
Input: 5
Output: 35

1 + (1+3) + (1+3+5) + ....(1+3+5+...+(2n-1))
2n-1 will always be odd number.
 */
import java.util.Scanner;

public class SpecialOddSeriesSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int totalSum = 0;
        for(int i=1; i<=(2*n-1); i+=2){
            sum += i;
            totalSum += sum;
        }
        System.out.println(totalSum);
    }
}
