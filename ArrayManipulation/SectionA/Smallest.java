package ArrayManipulation.SectionA;

public class Smallest {
    public static void main(String[] args) {
        int arr[] = {3, 4, -1, 1};
        int n= arr.length;
        int missing = 0 ;
        for (int i = 1; i < n+1; i++) {
            boolean found = false;
            
            for (int j = 0; j < n; j++) {

                if(arr[j]==i)
                {
                    found=true;
                    break;
                }
            }
            if(!found)
            {
                System.out.println("Smallest No. is : " + i);
                break;
            }
            
        }
       
    }
}
