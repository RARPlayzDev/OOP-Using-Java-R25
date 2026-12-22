import java.util.Scanner;

class Box
{
    int length;
    int breadth;
    int height;

    Box(int side)
    {
        length = breadth = height = side;
    }

    Box(int length, int breadth, int height)
    {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }

    int volume()
    {
        return length * breadth * height;
    }
}

public class p2
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("1. Cube");
        System.out.println("2. Cuboid");
        System.out.print("Choose a box type: ");
        int choice = sc.nextInt();

        Box box;
        if (choice == 1)
        {
            System.out.print("Enter side: ");
            int side = sc.nextInt();
            box = new Box(side);
        }
        else if (choice == 2)
        {
            System.out.print("Enter length, breadth, and height: ");
            int length = sc.nextInt();
            int breadth = sc.nextInt();
            int height = sc.nextInt();
            box = new Box(length, breadth, height);
        }
        else
        {
            System.out.println("Invalid choice.");
            sc.close();
            return;
        }

        System.out.println("Volume: " + box.volume());
        sc.close();
    }
}
