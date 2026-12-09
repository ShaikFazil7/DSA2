package SectionB;

public class SecondSmallest {
    public static void main(String[] args) {
        int arr[] = {20,30,40,10,50};
       int smallest = Integer.MAX_VALUE;
       int second = Integer.MAX_VALUE;

      for(int i=0; i<arr.length; i++)
      {
         if(arr[i]<smallest)
       {
        second = smallest;
        smallest = arr[i];
       }
      }
      System.out.println("Second Smallest : " + second);
    }
}
