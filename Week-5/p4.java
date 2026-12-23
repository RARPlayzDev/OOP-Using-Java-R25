class Parent
{
    int value = 100;

    void display()
    {
        System.out.println("Parent class method");
    }
}

class Child extends Parent
{
    int value = 200;

    void display()
    {
        System.out.println("Child class value: " + value);
        System.out.println("Parent class value: " + super.value);

        super.display();

        System.out.println("Child class method");
    }
}

public class p4
{
    public static void main(String[] args)
    {
        Child c = new Child();
        c.display();
    }
}