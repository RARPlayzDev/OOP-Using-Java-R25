import java.util.Scanner;

public class MethodsAndRecursion
{
    private static long factorial(int number)
    {
        if (number <= 1)
        {
            return 1;
        }
        return number * factorial(number - 1);
    }

    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer from 0 to 20: ");
        int number = scanner.nextInt();

        if (number < 0 || number > 20)
        {
            System.out.println("Enter a value in the range 0 to 20.");
        }
        else
        {
            System.out.println(number + "! = " + factorial(number));
        }

        scanner.close();
    }
}
