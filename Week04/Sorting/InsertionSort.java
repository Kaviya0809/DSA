package Week04.Sorting;

public class InsertionSort {
    public static void main(String[] args) {
        int arr[] = {11,34,22,5,66};
        int n = arr.length;
        insertionSort(arr, n);
    }
    static void insertionSort(int arr[] , int n) {
         for(int i=1; i<n;i++){
             int key = arr[i];
             int j = i-1;

             while(j>=0 && arr[j]>key){
                 arr[j+1] = arr[j];
                 j--;
             }
             arr[j+1] = key;
         }
        for(int k=0; k<n;k++){
            System.out.print(arr[k]+" ");
        }
    }
}
