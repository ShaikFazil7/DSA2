package SectionA;

public class LastK {
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        int k=3;
        int n =arr.length;

        int sum = 0;
        
        for(int i = n-k; i<n; i++)
        {
            sum += arr[i];
        }
        System.out.println("" + sum);
    }
}
