package SectionB;

public class Count {
    public static void main(String[] args) {
        int arr[] = {10, 20, 30, 40, 50, 20};
        int count = 0;
        int num = 10;
        for(int i=0; i<arr.length; i++)
        {
            if(arr[i]==num)
            {
                count++;
            }
        }
        System.out.println("Count : " + count);
    }
}
