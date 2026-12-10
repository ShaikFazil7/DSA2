package SectionB;

public class Pivot {
    public static void main(String[] args) {
        int arr[] = {1, 7, 3, 6, 5, 6};
        int n=arr.length;

        int totalSum = 0;

        for(int i=0; i<n; i++)
        {
            totalSum += arr[i];
        }

        int leftSum =0;

        for(int i=0; i<n; i++)
        {
           int rightSum = totalSum - leftSum - arr[i];

           if(rightSum ==  leftSum)
           {
            System.out.println(i);
            return;
           }
           leftSum += arr[i];
        }
        System.out.println("pivot index -1");
    }
}
