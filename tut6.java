
/**
 * Write a description of class tut6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class tut6
{
    public static void main(String[] args)
    {
        // creating an arry
        int[] age;
        age = new int[5];
        int [] rev_age = new int[5];
        int k = 0;
        for ( int i = 0; i < age.length; i++)
        {
            age[i] = (i+1) * 10;
        }
        
        for ( int i = 0; i < age.length; i++)
        {
            System.out.println(age[i]);
        }
        System.out.println(age.length);
        for ( int i = age.length -1; i >= 0 ; i--)
        {
            rev_age[k] = age[i];
            k++;
        }
        System.out.println("reveresed");
        for ( int i = 0; i < age.length; i++)
        {
            System.out.println(rev_age[i]);
        }
        
    }
}