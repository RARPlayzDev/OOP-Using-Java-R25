import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Student
{
    private String name;
    private int rollNumber;

    Student(String name, int rollNumber)
    {
        this.name = name;
        this.rollNumber = rollNumber;
    }

    @Override
    public boolean equals(Object object)
    {
        if (this == object)
        {
            return true;
        }
        if (!(object instanceof Student))
        {
            return false;
        }
        Student other = (Student) object;
        return rollNumber == other.rollNumber
                && Objects.equals(name, other.name);
    }

    @Override
    public int hashCode()
    {
        return rollNumber;
    }
}

class ObjectEquality
{
    public static void main(String[] args)
    {
        Student first = new Student("Asha", 25);
        Student second = new Student("Asha", 25);

        System.out.println("first == second: " + (first == second));
        System.out.println("first.equals(second): " + first.equals(second));
        System.out.println("first hash: " + first.hashCode());
        System.out.println("second hash: " + second.hashCode());

        Set<Student> students = new HashSet<Student>();
        students.add(first);
        students.add(second);
        System.out.println("Equal? " + students.contains(second));
    }
}
