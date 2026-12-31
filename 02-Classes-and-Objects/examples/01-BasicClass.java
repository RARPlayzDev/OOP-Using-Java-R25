class Student
{
    String name;
    int rollNumber;
    char grade;

    void displayDetails()
    {
        System.out.println("Student name: " + name);
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Final grade: " + grade);
    }
}

class BasicClass
{
    public static void main(String[] args)
    {
        Student studentA = new Student();
        studentA.name = "Asha";
        studentA.rollNumber = 25;
        studentA.grade = 'A';

        Student studentB = new Student();
        studentB.name = "Ravi";
        studentB.rollNumber = 26;
        studentB.grade = 'B';

        studentA.displayDetails();
        studentB.displayDetails();
    }
}
