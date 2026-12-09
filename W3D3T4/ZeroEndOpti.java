package W3D3T4;

public class ZeroEndOpti {
    public static void main(String[] args) {
        int arr[] ={0, 15, 0, 25, 40, 0, 10};
        int count=0;

        for(int num : arr)
        {
            if(num !=0)
            {
                arr[count++]=num;
            }
        }
        while(count < arr.length)
        {
            arr[count++]=0;
        }
        for(int num : arr)
        {
            System.out.println("" + num);
        }
    }

}
