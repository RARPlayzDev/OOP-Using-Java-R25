class Student
{
    private String name;
    private int marks;

    Student(String name, int marks)
    {
        if (name == null || name.trim().isEmpty())
        {
            throw new IllegalArgumentException("Name cannot be blank");
        }
        if (marks < 0 || marks > 100)
        {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        this.name = name;
        this.marks = marks;
    }

    public String getName()
    {
        return name;
    }

    public int getMarks()
    {
        return marks;
    }

    public void setMarks(int marks)
    {
        if (marks < 0 || marks > 100)
        {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }
        this.marks = marks;
    }

    public void displayDetails()
    {
        System.out.println("Student: " + name + ", marks: " + marks);
    }
}

class Encapsulation
{
    public static void main(String[] args)
    {
        Student student = new Student("Asha", 88);
        student.displayDetails();

        try
        {
            student.setMarks(-5);
        }
        catch (IllegalArgumentException exception)
        {
            System.out.println("Cannot set negative marks");
        }

        student.displayDetails();
        student.setMarks(91);
        student.displayDetails();
    }
}
