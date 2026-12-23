import java.util.Scanner;

public class p1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();

        System.out.println("Length: " + text.length());
        System.out.println("Uppercase: " + text.toUpperCase());
        System.out.println("Lowercase: " + text.toLowerCase());
        System.out.println("Trimmed: " + text.trim());

        System.out.print("Enter text to search for: ");
        String searchText = sc.nextLine();
        System.out.println("Contains \"" + searchText + "\": " + text.contains(searchText));

        sc.close();
    }
}
