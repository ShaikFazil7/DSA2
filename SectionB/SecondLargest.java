package SectionB;

public class SecondLargest {
    public static void main(String[] args) {
        int arr[] ={20,30,10,40,50};
        
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i=0; i<arr.length; i++)
        {
            if(arr[i]>largest)
            {
                second=largest;
                largest =arr[i];
            }
        }
        System.out.println("Second Largest : " + second);
    }
}
