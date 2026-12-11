package ArrayManipulation.SectionA;

import java.util.Arrays;

public class Replace {
    public static void main(String[] args) {
        int arr[] = {10, 40, 20, 30};

        int n=arr.length;

        int rank[] = new int[n];
        
        for (int i = 0; i < n; i++) {
            int count = 1;

            for (int j = 0; j < n; j++) {
                
                if(arr[j] < arr[i])
                {
                    count++;
                }
            }
          rank[i]=count++;
        }
       System.out.println("" + Arrays.toString(rank));
    }
}
