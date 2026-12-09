package SectionA;

import java.util.Scanner;

public class Average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0;
        System.out.println("Enter the size : ");
        int n = sc.nextInt();

        int arr[] = new int[n];

    System.out.println("Enter elements are :");
        for(int i=0; i<n; i++)
        {
            arr[i] =sc.nextInt();
            sum = sum+arr[i];
        }
        System.out.println("Sum : " + sum);
        double Avg = sum/n;
        System.out.println("Avg : " + Avg);
        
        
    }
}
