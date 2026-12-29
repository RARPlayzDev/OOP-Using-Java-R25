class ConstructorStudent
{
    int rollNumber;
    String name;

    ConstructorStudent()
    {
        rollNumber = 0;
        name = "Not assigned";
    }

    ConstructorStudent(String name)
    {
        rollNumber = 0;
        this.name = name;
    }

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
        ConstructorStudent defaultStudent = new ConstructorStudent();
        ConstructorStudent nameStudent = new ConstructorStudent("Anu");
        ConstructorStudent fullStudent = new ConstructorStudent(101, "Ravi");

        System.out.println("Default constructor:");
        defaultStudent.display();

        System.out.println("\nOne-parameter constructor:");
        nameStudent.display();

        System.out.println("\nTwo-parameter constructor:");
        fullStudent.display();
    }
}
