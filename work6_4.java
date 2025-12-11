import java.util.Scanner;

/**
 * Write a description of class work6_1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class work6_4
{
    public static void main(String[] args)
    {
        int[] values = {10,20,30,40,50};
        int sum = 0;
        for ( int i = 0; i < 5; i++)
        {
            System.out.println(values[i]);
            sum += values[i];
        }
        System.out.println(sum);
        System.out.println(sum/values.length);
        int high = values[0];
        int low = values[0];
        for ( int j = 0; j < 5; j++)
        {
            if ( values[j] > high)
            {
                high = values[j];
            }
        }
        for ( int k = 0; k < 5; k++)
        {
            if ( values[k] < low)
            {
                low = values[k];
            }
        }
        System.out.println(high);
        System.out.println(low);       
        Scanner input = new Scanner(System.in);
        System.out.println("enter length of new array");
        int len = input.nextInt();
        input.nextLine();
        int [] new_arr = new int[len];
        for( int a = 0; a < len; a++)
        {
             System.out.print("enter element for index "+a);
             new_arr[a] = input.nextInt();
        }
        for ( int k = 0; k < len; k++)
        {
            System.out.println(new_arr[k]);
        }
        
        
        
        
        
    }
}