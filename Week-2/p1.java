class Student
{
    int rollno;
    String name;
    int marks;

    void getData(int r, String n, int m)
    {
        rollno = r;
        name = n;
        marks = m;
    }

    void display()
    {
        System.out.println("Roll no: " + rollno);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class p1
{
    public static void main(String[] args)
    {
        Student s[] = new Student[3];

        s[0] = new Student();
        s[1] = new Student();
        s[2] = new Student();

        s[0].getData(1, "Aah", 85);
        s[1].getData(2, "Rahul", 90);
        s[2].getData(3, "Ravi", 78);

        System.out.println("STUDENT REPORT");

        for(int i = 0; i < 3; i++)
        {
            s[i].display();
        }
    }
}