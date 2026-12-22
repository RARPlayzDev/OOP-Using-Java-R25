class Employee
{
    int id;
    String name;

    Employee(int i, String n)
    {
        id = i;
        name = n;
    }

    void display()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
    }
}

public class p2
{
    public static void main(String[] args)
    {
        Employee[] employees = new Employee[3];

        employees[0] = new Employee(101, "Ram");
        employees[1] = new Employee(102, "Raj");
        employees[2] = new Employee(103, "Sam");

        for (int i = 0; i < 3; i++)
        {
            employees[i].display();
        }
    }
}
