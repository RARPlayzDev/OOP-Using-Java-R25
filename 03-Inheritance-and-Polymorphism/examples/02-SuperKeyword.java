class Employee
{
    private String name;
    private double salary;

    Employee(String name, double salary)
    {
        this.name = name;
        this.salary = salary;
        System.out.println("Employee constructor: " + name);
    }

    String getName()
    {
        return name;
    }

    double calculateSalary()
    {
        return salary;
    }
}

class Manager extends Employee
{
    Manager(String name, double salary)
    {
        super(name, salary);
        System.out.println("Manager constructor: " + name);
    }

    @Override
    double calculateSalary()
    {
        return super.calculateSalary() + 5000;
    }
}

class SuperKeyword
{
    public static void main(String[] args)
    {
        Manager manager = new Manager("Asha", 50000);
        System.out.println("Base salary: " + 50000);
        System.out.println("Manager salary: " + manager.calculateSalary());
    }
}
