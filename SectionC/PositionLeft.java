package SectionC;

import java.util.Arrays;

public class PositionLeft {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50};

        int temp = arr[0];

        for(int i=0; i<arr.length-1; i++)
        {
            arr[i] = arr[1+i];
        }
        arr[arr.length-1] = temp;

        System.out.println("Left rotate : " + Arrays.toString(arr));
    }
}
