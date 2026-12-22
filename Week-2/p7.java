import java.util.Scanner;

class GradedStudent
{
    int rollNumber;
    String name;
    int marks;

    void readData(Scanner sc, int studentNumber)
    {
        System.out.println("\nEnter details for student " + studentNumber);
        System.out.print("Enter roll number: ");
        rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter student name: ");
        name = sc.nextLine();

        System.out.print("Enter marks out of 100: ");
        marks = sc.nextInt();
        while (marks < 0 || marks > 100)
        {
            System.out.print("Enter valid marks (0-100): ");
            marks = sc.nextInt();
        }
    }

    String getGrade()
    {
        if (marks >= 90)
        {
            return "A";
        }
        else if (marks >= 80)
        {
            return "B";
        }
        else if (marks >= 70)
        {
            return "C";
        }
        else if (marks >= 60)
        {
            return "D";
        }
        else
        {
            return "F";
        }
    }

    void display()
    {
        System.out.println("Roll number: " + rollNumber
                + ", Name: " + name
                + ", Marks: " + marks
                + ", Grade: " + getGrade());
    }
}

public class p7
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

        GradedStudent[] students = new GradedStudent[count];
        for (int i = 0; i < students.length; i++)
        {
            students[i] = new GradedStudent();
            students[i].readData(sc, i + 1);
        }

        System.out.println("\nStudent Grades");
        for (GradedStudent student : students)
        {
            student.display();
        }

        sc.close();
    }
}
