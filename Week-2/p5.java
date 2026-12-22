import java.util.Scanner;

class StudentInput
{
    int rollNumber;
    String name;

    void readData(Scanner sc)
    {
        System.out.print("Enter roll number: ");
        rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter student name: ");
        name = sc.nextLine();
    }

    void display()
    {
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Name: " + name);
    }
}

public class p5
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        StudentInput student = new StudentInput();

        student.readData(sc);

        System.out.println("\nStudent Details");
        student.display();

        sc.close();
    }
}
