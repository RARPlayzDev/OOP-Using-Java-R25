public class p3
{
    int add(int a, int b)
    {
        return a + b;
    }

    int add(int a, int b, int c)
    {
        return a + b + c;
    }

    double add(double a, double b)
    {
        return a + b;
    }

    public static void main(String[] args)
    {
        p3 demo = new p3();

        System.out.println("Sum of two integers: " + demo.add(10, 20));
        System.out.println("Sum of three integers: " + demo.add(10, 20, 30));
        System.out.println("Sum of two decimal numbers: " + demo.add(2.5, 3.5));
    }
}
