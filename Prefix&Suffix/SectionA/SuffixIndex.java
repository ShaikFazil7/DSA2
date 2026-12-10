package SectionA;

public class SuffixIndex {
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        int k=3;
        int n =arr.length;
        int suffix[] = new int[n];

        suffix[n-1] = arr[n-1];

        for(int i=n-2; i>=k; i--)
        {
            suffix[i] = arr[i] + suffix[i+1];
        }
        System.out.println("" + suffix[3]);
    }
}
