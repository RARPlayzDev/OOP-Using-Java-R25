import java.util.Scanner;

public class ArrayBasics
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("How many integers will you enter? ");
        int count = scanner.nextInt();

        if (count <= 0 || count > 1000)
        {
            System.out.println("Enter a count from 1 to 1000.");
            scanner.close();
            return;
        }

        int[] numbers = new int[count];
        long sum = 0;
        int minimum = Integer.MAX_VALUE;
        int maximum = Integer.MIN_VALUE;

        for (int index = 0; index < numbers.length; index++)
        {
            System.out.print("Enter integer " + (index + 1) + ": ");
            numbers[index] = scanner.nextInt();
            sum += numbers[index];
            minimum = Math.min(minimum, numbers[index]);
            maximum = Math.max(maximum, numbers[index]);
        }

        System.out.println("Count: " + numbers.length);
        System.out.println("Sum: " + sum);
        System.out.println("Minimum: " + minimum);
        System.out.println("Maximum: " + maximum);

        scanner.close();
    }
}
