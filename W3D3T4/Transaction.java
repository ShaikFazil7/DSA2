package W3D3T4;

public class Transaction {
    public static void main(String[] args) {
        
        int arr[] = {15, 20, 30, 40, 50, 65, 76, 80};
        int target = 90;

        for(int i=0; i<arr.length; i++)
        {
            for (int j = i ; j < arr.length; j++) {
                if(arr[i]+arr[j]==target)
                {
                System.out.println(arr[i] + " + " + arr[j] + " = " + target);
                }
            }
        }
    }
}
