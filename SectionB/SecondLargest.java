package SectionB;
import java.util.Arrays;

public class SecondLargest {
    public static void main(String[] args) {
        int arr[] ={20,30,10,40,50};
        Arrays.sort(arr);
        System.out.println("Sort : " + Arrays.toString(arr));
       
        System.out.println("Second Largest : " + arr[arr.length-2]);
    }
}
