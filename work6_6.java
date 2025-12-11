
/**
 * Write a description of class work6_6 here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class work6_6
{
    public static void main(String[] args)
    {
        int[][] info = new int[2][2];
        int mult = 10;
        for ( int i = 1; i <= 2; i++)
        {
            for ( int j = 1; j <= 2; j++)
            {
                info[i-1][j-1] = mult * i * i;
            }
        }
        
        for ( int i = 0; i < 2; i++)
        {
            for ( int j = 0; j < 2; j++)
            {
                System.out.print(info[i][j] + "  ");
            }
            System.out.println();
        }
        // total marks
        int total = 0;
        for ( int i = 0; i < 2; i++)
        {
            for ( int j = 0; j < 2; j++)
            {
                total += info[i][j];
            }
            System.out.println("total of student "+i+1 + "is " + total);
            total = 0;
        }
    }
}