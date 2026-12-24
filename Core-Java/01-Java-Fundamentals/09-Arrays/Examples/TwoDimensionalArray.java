public class TwoDimensionalArray
{
    public static void main(String[] args)
    {
        int[][] marks = {
            {82, 91, 77},
            {74, 88, 95}
        };

        for (int row = 0; row < marks.length; row++)
        {
            int total = 0;
            for (int column = 0; column < marks[row].length; column++)
            {
                total += marks[row][column];
            }
            System.out.println("Student " + (row + 1) + " total: " + total);
        }
    }
}
