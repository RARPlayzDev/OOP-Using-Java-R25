import java.util.Scanner;
import java.util.StringTokenizer;

public class p4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a sentence: ");
        String sentence = sc.nextLine();

        StringTokenizer tokens = new StringTokenizer(sentence);
        int tokenCount = tokens.countTokens();
        System.out.println("Tokens:");
        while (tokens.hasMoreTokens())
        {
            System.out.println(tokens.nextToken());
        }

        System.out.println("Number of tokens: " + tokenCount);
        sc.close();
    }
}
