package ArrayManipulation.SectionA;

public class Rearrange {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4, 5};

        int n= arr.length;

        for (int i = 0; i<n-1; i++) 
            {
            if(n%2==0)
            {
                if(arr[i]<arr[i+1])
                {
                    int temp = arr[i];
                    arr[i] = arr[i+1];
                    arr[i+1] = temp;
                }
            }
        }
    }
}
