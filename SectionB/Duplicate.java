package SectionB;

public class Duplicate {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50, 20, 10};

        System.out.println("Duplicate elements: ");
        for(int i=0; i<arr.length; i++)
        {
            int count =0;
            for (int j = 0; j < arr.length; j++) {
                
                if(arr[i]==arr[j])
                {
                    count++;
                }
            }
           if(count>1)
           {
            boolean found = false;

            for (int k = 0; k < i; k++) {
                if(arr[i]==arr[k])
                {
                    found = true;
                    break;
                }
            }
             if(!found)
             {
                System.out.println("" + arr[i]);
             }
           }
          
        }
        
    }
}


//O(n*n)