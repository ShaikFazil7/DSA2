package W3D3T4;

import java.util.HashSet;

public class TransactionOpt {
    public static void main(String[] args) {
        int arr[] = {15, 20, 30, 40, 50, 65, 76, 80};
        int target = 90 ;

        HashSet<Integer> seen = new HashSet<>();
        boolean found =false;

        for(int num : arr)
        {
            int total = target - num;
            if(seen.contains(total))
            {
                System.out.println(total + " + " + num + " = " + target);
                found =true;
                break;
            }
            seen.add(num);
        }
        if(!found)
        {
            System.out.println("" + target);
        }
    }
}