abstract class Shape
{
    private String name;

    Shape(String name)
    {
        this.name = name;
    }

    String getName()
    {
        return name;
    }

    abstract double area();

    void display()
    {
        System.out.println("Shape name: " + getName());
        System.out.println("Area: " + area());
    }
}

class Circle extends Shape
{
    private double radius;

    Circle(String name, double radius)
    {
        super(name);
        this.radius = radius;
    }

    @Override
    double area()
    {
        return 3.14159 * radius * radius;
    }
}

class Rectangle extends Shape
{
    private double length;
    private double width;

    Rectangle(String name, double length, double width)
    {
        super(name);
        this.length = length;
        this.width = width;
    }

    @Override
    double area()
    {
        return length * width;
    }
}

class AbstractClass
{
    public static void main(String[] args)
    {
        Shape circle = new Circle("Circle", 5);
        Shape rectangle = new Rectangle("Rectangle", 6, 4);

        circle.display();
        rectangle.display();
    }
}
