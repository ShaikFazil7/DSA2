package SectionB;

public class CommonElement {
    public static void main(String[] args) {
        int arr1[] = {10, 20, 30, 40, 50};
        int arr2[] = {20, 30, 70, 80, 90};

        for(int i=0; i<arr1.length; i++)
        {
            for (int j = 0; j < arr2.length; j++) {
                if(arr1[i]==arr2[j])
                {
                    System.out.println("Common Element : " + arr1[i]);
                }
                
            }
        }
    }
}
