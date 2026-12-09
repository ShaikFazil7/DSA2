package W3D3T4;

public class Profit {
    public static void main(String[] args) {
        int[] arr = {-5, 2, 3, -1, 4, -8, 6};

        int maxSum = Integer.MIN_VALUE;
        int startIdx=0 , endIdx=0;

        for (int i = 0; i < arr.length; i++) {
            int currentSum = 0;
             for (int j = i; j < arr.length; j++){
                 currentSum += arr[j];
                 if(currentSum > maxSum)
                 {
                    maxSum =currentSum;
                    startIdx=i;
                    endIdx = j;
                 }
             }
        }
         System.out.println("Maximum Profit: " + maxSum);
        System.out.print("Subarray: [");

        for (int i = startIdx; i <= endIdx; i++) {
            System.out.print(arr[i]);

            if (i < endIdx) {
                System.out.print(", ");
            }
        }

        System.out.println("]");
    }
}
