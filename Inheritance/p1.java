import java.util.Scanner;
import java.util.*;

class Person
{
    String name;
    int age;

    void getPersonData(Scanner sc)
    {
        System.out.print("Enter name: ");
        name = sc.nextLine();

        System.out.print("Enter age: ");
        age = sc.nextInt();
    }
}

class Student extends Person
{
    int rollno;

    void getStudentData(Scanner sc)
    {
        System.out.print("Enter roll number: ");
        rollno = sc.nextInt();
    }

    void display()
    {
        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Roll number: " + rollno);
    }
}

public class p1
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        Student s = new Student();

        s.getPersonData(sc);
        s.getStudentData(sc);

        System.out.println("\nSTUDENT DETAILS");
        s.display();

        sc.close();
    }
}