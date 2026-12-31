class Student
{
    private String name;
    private int rollNumber;

    Student()
    {
        this("Unassigned", 0);
    }

    Student(String name)
    {
        this(name, 0);
    }

    Student(String name, int rollNumber)
    {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    void displayDetails()
    {
        System.out.println("Student: " + name + ", roll: " + rollNumber);
    }
}

class Constructors
{
    public static void main(String[] args)
    {
        Student defaultStudent = new Student();
        Student namedStudent = new Student("Asha");
        Student completeStudent = new Student("Ravi", 26);

        defaultStudent.displayDetails();
        namedStudent.displayDetails();
        completeStudent.displayDetails();
    }
}
