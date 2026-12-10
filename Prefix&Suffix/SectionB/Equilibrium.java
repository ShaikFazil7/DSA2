package SectionB;

public class Equilibrium {
    public static void main(String[] args) {
        int arr[] = {1, 3, 5, 2, 2};
        int n= arr.length;

        for(int i=0; i<n; i++)
        {
            int leftSum = 0;
            int rightSum = 0;

            for(int j=0; j<i; j++)
            {
                leftSum += arr[i];
            }

            for(int k=i+1; k<n; k++)
            {
                rightSum += arr[i];
            }

            if(rightSum==leftSum)
            {
                System.out.println(i);
            }
        }
        System.out.println(" Equilibrium !!! ");
    }
}
