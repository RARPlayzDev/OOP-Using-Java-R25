class Student
{
    private static int studentCount;
    private String name;

    Student(String name)
    {
        this.name = name;
        studentCount++;
    }

    void register()
    {
        System.out.println("Registered: " + name);
    }

    static int getStudentCount()
    {
        return studentCount;
    }

    static double calculateAverage(int totalMarks, int studentCount)
    {
        if (studentCount == 0)
        {
            return 0.0;
        }
        return (double) totalMarks / studentCount;
    }
}

class StaticMembers
{
    public static void main(String[] args)
    {
        Student studentA = new Student("Asha");
        Student studentB = new Student("Ravi");

        studentA.register();
        studentB.register();

        System.out.println("Student count: " + Student.getStudentCount());
        System.out.println("Average marks: " + String.format("%.2f",
                Student.calculateAverage(179, Student.getStudentCount())));
    }
}
