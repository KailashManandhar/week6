import java.util.Scanner;

/**
 * Write a description of class work6_5 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class work6_5
{
    public static void main(String[] args)
    {
        String[] dis = {"morang","kathmandu","kaski","sindhuli"};
        for (int i = 0; i < dis.length; i++)
        {
            System.out.println(i+1 + " . " + dis[i]);
        }
        Scanner input = new Scanner(System.in);
        System.out.println("enter length of new array");
        int len = input.nextInt();
        input.nextLine();
        String [] new_arr = new String[len];
        for( int a = 0; a < len; a++)
        {
             System.out.print("enter element for index "+a+ "  ");
             new_arr[a] = input.nextLine();
        }
        for ( int k = 0; k < len; k++)
        {
            System.out.println(new_arr[k]);
        }
    }
}