import java.util.Scanner;

class ConstructorStudent
{
    int rollNumber;
    String name;

    ConstructorStudent(int rollNumber, String name)
    {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    void display()
    {
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Name: " + name);
    }
}

public class p1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter roll number: ");
        int rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        ConstructorStudent student = new ConstructorStudent(rollNumber, name);
        student.display();

        sc.close();
    }
}
