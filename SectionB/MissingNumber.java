package SectionB;

public class MissingNumber {
    public static void main(String[] args) {
        int arr[]={1,3,4,5,6};
        int n = arr.length + 1;

        int sum = n* (n+1)/2;
        int total =0;

        for(int i=0; i<arr.length; i++)
        {
            total = total+arr[i];
        }

        int missing = sum-total;

        System.out.println("" + missing);


    }
}
