package SectionB;

public class SortedInAsc {
    public static void main(String[] args) {
        int arr[] = {10,20,30,40,50};

        boolean sorted =true;

        for(int i=0; i<arr.length-1; i++)
        {
            if(arr[i] > arr[i+1])
            {
                sorted = false;
            }
        }
        if(sorted)
        {
            System.out.println("Asc");
        }
        else
        {
            System.out.println("Desc");
        }
    }
}
