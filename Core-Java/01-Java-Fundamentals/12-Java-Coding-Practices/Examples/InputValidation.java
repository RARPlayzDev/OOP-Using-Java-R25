import java.util.Scanner;

public class InputValidation
{
    private static boolean isValidScore(int score)
    {
        return score >= 0 && score <= 100;
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a score from 0 to 100: ");
        if (!scanner.hasNextInt())
        {
            System.out.println("Invalid input: enter a whole number.");
            scanner.close();
            return;
        }

        int score = scanner.nextInt();
        if (!isValidScore(score))
        {
            System.out.println("Invalid score: value must be from 0 to 100.");
        }
        else
        {
            System.out.println("Accepted score: " + score);
        }

        scanner.close();
    }
}
