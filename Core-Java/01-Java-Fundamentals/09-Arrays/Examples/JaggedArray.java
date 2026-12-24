public class JaggedArray
{
    public static void main(String[] args)
    {
        int[][] values = {
            {1, 2},
            {3, 4, 5},
            {6}
        };

        for (int row = 0; row < values.length; row++)
        {
            int rowSum = 0;
            System.out.print("Row " + (row + 1) + ": ");

            for (int column = 0; column < values[row].length; column++)
            {
                System.out.print(values[row][column] + " ");
                rowSum += values[row][column];
            }

            System.out.println("| Sum: " + rowSum);
        }
    }
}
