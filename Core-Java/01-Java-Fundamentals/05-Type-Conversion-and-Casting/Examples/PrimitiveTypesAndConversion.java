import java.util.Scanner;

public class PrimitiveTypesAndConversion
{
    public static void main(String[] args)
    {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int wholeNumber = scanner.nextInt();

        System.out.print("Enter a decimal number: ");
        double decimalNumber = scanner.nextDouble();

        long widenedToLong = wholeNumber;
        double widenedToDouble = wholeNumber;
        int narrowedToInt = (int) decimalNumber;

        System.out.println("int value: " + wholeNumber);
        System.out.println("Widened to long: " + widenedToLong);
        System.out.println("Widened to double: " + widenedToDouble);
        System.out.println("Narrowed to int: " + narrowedToInt);

        scanner.close();
    }
}
