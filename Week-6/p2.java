abstract class Shape {
    abstract void area();

    void display() {
        System.out.println("Calculating area");
    }
}

class Circle extends Shape {
    double radius = 5;

    @Override
    void area() {
        System.out.println("Area of Circle: " +
                (3.14 * radius * radius));
    }
}

class Rectangle extends Shape {
    int length = 10, breadth = 5;

    @Override
    void area() {
        System.out.println("Area of Rectangle: " +
                (length * breadth));
    }
}

public class p2 {
    public static void main(String[] args) {
        Shape s;

        s = new Circle();
        s.display();
        s.area();

        s = new Rectangle();
        s.display();
        s.area();
    }
}