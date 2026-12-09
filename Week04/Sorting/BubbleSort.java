package Week04.Sorting;

public class BubbleSort {
    public static void main(String[] args) {
        int arr[] = {11,34,22,5,66};
        int n = arr.length;
        bubbleSort(arr, n);
    }
    static void bubbleSort(int arr[] , int n){
        int i, j, temp;
        boolean swap;
        for(i=0; i<n-1; i++){
            swap = false;
            for(j=0; j<n-i-1;j++){
                if(arr[j]>arr[j+1]){
                    temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    swap = true;
                }
            }
            if(swap==false) break;
        }
        for(int k=0; k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
