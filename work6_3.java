import java.util.Scanner;

/**
 * Write a description of class work6_1 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class work6_3
{
    public static void main(String[] args)
    {
        String[] stu = {"saroj","sushant","ujjwal","rabina","sandesh"};
        for ( int i = 0; i < 5; i++)
        {
            System.out.println(stu[i]);
        }
        System.out.println(stu[2]);
        stu[4] = "ram";
        System.out.println(stu[4]);
        Scanner input = new Scanner(System.in);
        System.out.println("enter index");
        int n = input.nextInt();
        System.out.println("enter name to change");
        input.nextLine();
        String s = input.nextLine();
        stu[n] = s;
        for ( int i = 0; i < 5; i++)
        {
            System.out.println(stu[i]);
        }
        
        
        
    }
}