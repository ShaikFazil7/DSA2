package TWOPOINTERS;

public class SumEqTarget {
    public static void main(String[] args) {
        int arr[] = {1, 2, 4, 6, 8, 9};
        int n = arr.length;
        int target = 10;
        int left = 0;
        int right = n-1;

            while(left < right)
            {
                int sum = arr[left] + arr[right];
                if(sum == target)
                {
                    System.out.println(arr[left] + "+" + arr[right]);
                    left++;
                    right--;
                }
                else if(sum < target)
                {
                    left++;
                }
                else
                {
                    right--;
                }
         }
    }
}
