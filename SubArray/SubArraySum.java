package SubArray;

public class SubArraySum {
    public static void main(String[] args) {
        int arr[] = {1, 2, 3, 4};
        int n = arr.length;
        int count = 0;
        for (int i = 0; i < n; i++) {

            for (int j = i; j < n; j++) {
                
                count++;
            }
            
        }
         System.out.println(count);
    }
}
