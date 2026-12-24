import java.util.Scanner;

public class Operators
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter two integers: ");
        int first = scanner.nextInt();
        int second = scanner.nextInt();

        System.out.println("Sum: " + (first + second));
        System.out.println("Difference: " + (first - second));
        System.out.println("Product: " + (first * second));
        System.out.println("First is greater: " + (first > second));
        System.out.println("Both are positive: " + (first > 0 && second > 0));

        if (second != 0)
        {
            System.out.println("Integer quotient: " + (first / second));
            System.out.println("Remainder: " + (first % second));
        }
        else
        {
            System.out.println("Division and remainder are undefined for a zero divisor.");
        }

        scanner.close();
    }
}
