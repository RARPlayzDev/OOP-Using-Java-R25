import java.util.Scanner;

public class p2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter text: ");
        String text = sc.nextLine();

        StringBuffer buffer = new StringBuffer(text);
        buffer.append(" Java");
        System.out.println("StringBuffer after append: " + buffer);
        buffer.reverse();
        System.out.println("StringBuffer after reverse: " + buffer);

        StringBuilder builder = new StringBuilder(text);
        builder.append(" Java");
        System.out.println("StringBuilder after append: " + builder);
        builder.reverse();
        System.out.println("StringBuilder after reverse: " + builder);

        sc.close();
    }
}
