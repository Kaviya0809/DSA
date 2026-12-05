package Week03.mathConcepts;
/*
Special Series => Sum of series
Input: 5
Output: 35

1 + (1+2) + (1+2+3) + ....(1+2+3+...+n)
 */
import java.util.Scanner;

public class SpecialSeriesSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int sum = 0;
        int totalSum = 0;
        for(int i=1; i<=n; i++){
            sum += i;
            totalSum += sum;
        }
        System.out.println(totalSum);
    }
}
