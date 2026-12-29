class ChainedStudent
{
    int rollNumber;
    String name;

    ChainedStudent()
    {
        this("Not assigned");
    }

    ChainedStudent(String name)
    {
        this(0, name);
    }

    ChainedStudent(int rollNumber, String name)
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

public class p5
{
    public static void main(String[] args)
    {
        ChainedStudent defaultStudent = new ChainedStudent();
        ChainedStudent nameStudent = new ChainedStudent("Anu");
        ChainedStudent fullStudent = new ChainedStudent(101, "Ravi");

        System.out.println("Default constructor:");
        defaultStudent.display();

        System.out.println("\nOne-parameter constructor:");
        nameStudent.display();

        System.out.println("\nTwo-parameter constructor:");
        fullStudent.display();
    }
}
