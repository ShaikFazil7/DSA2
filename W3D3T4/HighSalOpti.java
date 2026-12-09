package W3D3T4;

public class HighSalOpti {
    public static void main(String[] args) {
        int arr[]={45000, 65000, 35000, 90000, 65000, 80000};
        int highest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int num : arr)
        {
            if(num>highest)
            {
                second=highest;
                highest=num;
            }
            else if(num > second && num != highest)
            {
                second=num;
            }

        }
        System.out.println("" + second);
    }
}
