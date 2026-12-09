package W3D3T4;

public class Duplicate {
    public static void main(String[] args) {
        int arr[] = {101, 102, 103, 104, 101, 105, 104};
       
        int count =0 ;

        for(int i=0; i<arr.length; i++)
        {
             
            for (int j = 0; j < arr.length; j++) {
                if(arr[i]==arr[j])
                {
                   count++;
                }
            }
            if(count>1)
            {
                boolean duplicate = false;
                for (int k = 0; k < i; k++) {
                    if(arr[i]==arr[k])
                    {
                        duplicate= true;
                    }
                }
                if(duplicate)
            {
                System.out.println("" + arr[i]);
            }
            }
        }
    }
}
