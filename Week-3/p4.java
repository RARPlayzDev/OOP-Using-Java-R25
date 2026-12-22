class Student {
    int rollno;
    String name;

    Student(int rollno, String name) {
        this.rollno = rollno;
        this.name = name;
    }

    void display() {
        System.out.println("Roll Number: " + rollno);
        System.out.println("Name: " + name);
    }

    protected void finalize() {
        System.out.println("Object is destroyed");
    }
}
public class p4 {
    public static void main(String[] args) {
        Student s1 = new Student(101, "Karthik");

        s1.display();

        s1 = null;
        System.gc();
    }
}
