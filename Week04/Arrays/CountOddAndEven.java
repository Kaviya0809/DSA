package Week04.Arrays;
/*
Given an array arr[] of positive integers. The task is to return the count of the number of odd and even elements in the array.
Note: Return two elements where the first one in the count of odd & second one is the count of even.
Examples:
Input: arr[] = [1, 2, 3, 4, 5]
Output: 3 2
 */
import java.util.Scanner;

public class CountOddAndEven {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = in.nextInt();
        }
        int sum1 = 0;
        int sum2 = 0;
        for(int i= 0; i<arr.length; i++){
            if(arr[i] %2 == 0){
                sum2 ++;
            }else{
                sum1 ++;
            }
        }
        System.out.println(sum1 + " " + sum2);
    }
}
