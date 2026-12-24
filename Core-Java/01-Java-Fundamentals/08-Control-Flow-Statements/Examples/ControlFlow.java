import java.util.Scanner;

public class ControlFlow
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a positive integer: ");
        int number = scanner.nextInt();

        if (number <= 0 || number > 1_000_000)
        {
            System.out.println("Enter a number from 1 to 1000000.");
            scanner.close();
            return;
        }

        long sum = 0;
        for (int value = 1; value <= number; value++)
        {
            sum += value;
        }

        String parity = number % 2 == 0 ? "even" : "odd";
        System.out.println("The number is " + parity + ".");
        System.out.println("Sum from 1 to " + number + ": " + sum);

        scanner.close();
    }
}
