enum Term
{
    FIRST_YEAR,
    SECOND_YEAR,
    FINAL_YEAR
}

class Teacher
{
    private String name;

    Teacher(String name)
    {
        this.name = name;
    }

    String getName()
    {
        return name;
    }
}

class Student
{
    private String name;

    Student(String name)
    {
        this.name = name;
    }

    String getName()
    {
        return name;
    }
}

class Course
{
    private String title;
    private Teacher teacher;
    private Student[] students;
    private Term term;

    Course(String title, Teacher teacher, Student[] students, Term term)
    {
        this.title = title;
        this.teacher = teacher;
        this.students = students;
        this.term = term;
    }

    void displayDetails()
    {
        System.out.println("Course: " + title);
        System.out.println("Teacher: " + teacher.getName());
        for (Student student : students)
        {
            System.out.println("Student: " + student.getName());
        }
        System.out.println("Term: " + term);
    }
}

class Composition
{
    public static void main(String[] args)
    {
        Teacher teacher = new Teacher("Dr. Meera");
        Student[] students =
        {
            new Student("Asha"),
            new Student("Ravi")
        };

        Course course =
                new Course("Java OOP", teacher, students, Term.SECOND_YEAR);
        course.displayDetails();
    }
}
