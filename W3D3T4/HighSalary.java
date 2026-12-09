package W3D3T4;

public class HighSalary {
    public static void main(String[] args) {
        int salary[]={45000, 65000, 35000, 90000, 65000, 80000};
        
        int highest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;

        for(int i=0; i<salary.length; i++)
        {
            if(salary[i]>highest)
            {
                second=highest;
                highest=salary[i];
            }
            else if(salary[i] > second && salary[i] != highest)
            {
                second = salary[i];
            }
        }
        System.out.println("" + second);

    }
}
