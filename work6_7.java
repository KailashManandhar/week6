
/**
 * Write a description of class work6_7 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class work6_7
{
    public static void main(String[] args)
    {
        String[][] seats = new String[2][3];
        for ( int i = 0; i < 2; i++)
        {
            for ( int j = 0; j < 3; j++)
            {
                if (i ==0)
                {
                    seats[i][j] = "row " + j;
                }
                else
                {
                    seats[i][j] = ".";
                }
            }
        }
        for ( int i = 0; i < 2; i++)
        {
            for ( int j = 0; j < 3; j++)
            {
                System.out.print(seats[i][j]);
            }
            System.out.println();
        }
    }
    
}