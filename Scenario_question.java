public class Scenario_question
{
    public static void main(String[] args)
    {
        String[] categories = {"fiction","nepali"};
        String[][] titles = {{"tit1","tit2"}};
        double[][] prices = {{100,200}};
        
        for (int i = 0; i < 2; i++)
        {
            for (int j = 0; j < 3; j++)
            {
                if (j == 0)
                {
                    System.out.print(categories[i] + "  ");
                }
                else if (j == 1)
                {
                    System.out.print(titles[0][i] + "  ");
                }
                else
                {
                    System.out.print(prices[0][i] + "  ");
                }
            }
            System.out.println();
        }
    }
}
