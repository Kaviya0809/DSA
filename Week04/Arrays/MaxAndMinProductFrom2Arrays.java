package Week04.Arrays;
/*
Given two arrays of arr1 and arr2, the task is to calculate the product of the maximum element of the first array arr1, and minimum element of the second array arr2.
Examples :
Input : arr1[] = [5, 7, 9, 3, 6, 2],  arr2[] = [1, 2, 6, 1, 9]
Output : 9
 */
import java.util.Scanner;

public class MaxAndMinProductFrom2Arrays {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int n1 = in.nextInt();
        int arr1[] = new int[n1];
        for (int i = 0; i < n1; i++) {
            arr1[i] = in.nextInt();
        }
        int n2 = in.nextInt();
        int arr2[] = new int[n2];
        for (int i = 0; i < n2; i++) {
            arr2[i] = in.nextInt();
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for(int i=0; i<arr1.length; i++){
            if(arr1[i]>max){
                max = arr1[i];
            }
        }
        for(int i=0; i<arr2.length;i++){
            if(arr2[i]<min){
                min = arr2[i];
            }
        }
        System.out.println(min*max);
    }
}
