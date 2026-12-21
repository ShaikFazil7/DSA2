package TWOPOINTERS;

public class RemoveDuplicates {
    public static void main(String[] args) {
        int arr[] = {1, 1, 2, 2, 3, 4, 4};
        int n = arr.length;

        int left = 0;

        for(int right=0; right<n; right++)
        {
            if(arr[left] != arr[right])
            {
                left++;
                arr[left] = arr[right];
            }
        }
        System.out.println("" + (left + 1));
       for (int i = 0; i <= left; i++) {
           System.out.print(arr[i] + " ");
       }
    }   
}
