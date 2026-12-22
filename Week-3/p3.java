import java.util.Scanner;

class NumberPair
{
    int first;
    int second;

    NumberPair(int first, int second)
    {
        this.first = first;
        this.second = second;
    }

    NumberPair add(NumberPair other)
    {
        return new NumberPair(first + other.first, second + other.second);
    }

    void display()
    {
        System.out.println(first + ", " + second);
    }
}

public class p3
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the first pair of numbers: ");
        NumberPair first = new NumberPair(sc.nextInt(), sc.nextInt());

        System.out.print("Enter the second pair of numbers: ");
        NumberPair second = new NumberPair(sc.nextInt(), sc.nextInt());

        NumberPair sum = first.add(second);
        System.out.print("Sum pair: ");
        sum.display();

        sc.close();
    }
}
