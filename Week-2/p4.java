class StaticStudent
{
    static int studentCount = 0;
    String name;

    StaticStudent(String studentName)
    {
        name = studentName;
        studentCount++;
    }

    static void displayStudentCount()
    {
        System.out.println("Number of students: " + studentCount);
    }

    void displayName()
    {
        System.out.println("Name: " + name);
    }
}

public class p4
{
    public static void main(String[] args)
    {
        StaticStudent s1 = new StaticStudent("Aah");
        StaticStudent s2 = new StaticStudent("Rahul");

        s1.displayName();
        s2.displayName();
        StaticStudent.displayStudentCount();
    }
}
