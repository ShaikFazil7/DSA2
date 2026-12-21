package TWOPOINTERS;

public class Consecutive {
    public static void main(String[] args) {
        int arr[] = {2, 1, 5, 1, 3, 2};
        int n = arr.length;
        int k = 3;

        int sum = 0;

        for (int i = 0; i < k; i++) {
            sum = sum + arr[i];
        }
        System.out.println(sum);
        for(int i = k; i < n; i++)
        {
            sum = sum - arr[i - k];
            sum = sum + arr[i];
            System.out.println(sum);
        }
    }
}
