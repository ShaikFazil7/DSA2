package SectionA;

public class PrefixIndex {
    public static void main(String[] args) {
        int arr[] = {2, 4, 6, 8, 10};
        int k=3;
        int n =arr.length;
        int prefix[] = new int[n];
        prefix[0] = arr[0];

        for(int i=1; i<=k; i++)
        {
            prefix[i] = prefix[i-1] + arr[i];
        }
         System.out.println("" + prefix[3]);
    }
}
