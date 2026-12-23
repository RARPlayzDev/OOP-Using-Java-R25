import java.util.Scanner;
import java.util.Stack;

public class p3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        Stack<String> books = new Stack<String>();

        System.out.print("Enter number of books: ");
        int count = sc.nextInt();
        sc.nextLine();

        if (count < 0)
        {
            System.out.println("Number of books cannot be negative.");
            sc.close();
            return;
        }

        for (int i = 0; i < count; i++)
        {
            System.out.print("Enter book title " + (i + 1) + ": ");
            books.push(sc.nextLine());
        }

        System.out.println("\nBooks are removed from the top of the stack:");
        while (!books.empty())
        {
            System.out.println(books.pop());
        }

        sc.close();
    }
}
