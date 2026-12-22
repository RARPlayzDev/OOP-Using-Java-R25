import java.util.Scanner;

class StudentRecord
{
    int rollNumber;
    String name;

    void readData(Scanner sc, int studentNumber)
    {
        System.out.println("\nEnter details for student " + studentNumber);
        System.out.print("Enter roll number: ");
        rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter student name: ");
        name = sc.nextLine();
    }

    void display()
    {
        System.out.println("Roll number: " + rollNumber + ", Name: " + name);
    }
}

public class p6
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int count = sc.nextInt();

        if (count <= 0)
        {
            System.out.println("Number of students must be positive.");
            sc.close();
            return;
        }

        StudentRecord[] students = new StudentRecord[count];
        for (int i = 0; i < students.length; i++)
        {
            students[i] = new StudentRecord();
            students[i].readData(sc, i + 1);
        }

        System.out.println("\nStudent Details");
        for (StudentRecord student : students)
        {
            student.display();
        }

        sc.close();
    }
}
