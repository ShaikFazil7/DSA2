package Sorting;

public class InsertionSort {
    public static void main(String[] args) {
        int arr[]= {5, 3, 4, 1, 2};
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            
            int num = arr[i];
            int t = i-1;

            while(t>=0 && arr[t]>num)
            {
                arr[t+1]=arr[t];
                t--;
            }
            arr[t+1]=num;
        }
        for (int i = 0; i < n; i++) {
           System.out.print(arr[i] + " "); 
        }
    }
}
