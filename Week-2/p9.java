import java.util.Scanner;

public class p9
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        long longValue = number;
        float floatValue = number;
        double doubleValue = number;

        System.out.println("int value: " + number);
        System.out.println("Widened to long: " + longValue);
        System.out.println("Widened to float: " + floatValue);
        System.out.println("Widened to double: " + doubleValue);

        sc.close();
    }
}
