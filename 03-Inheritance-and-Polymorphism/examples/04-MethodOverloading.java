class Calculator
{
    int add(int first, int second)
    {
        return first + second;
    }

    double add(double first, double second)
    {
        return first + second;
    }

    int add(int first, int second, int third)
    {
        return first + second + third;
    }
}

class MethodOverloading
{
    public static void main(String[] args)
    {
        Calculator calculator = new Calculator();

        System.out.println("Two integers: " + calculator.add(10, 20));
        System.out.println("Two doubles: " + calculator.add(2.5, 3.5));
        System.out.println("Three integers: " + calculator.add(1, 2, 3));
    }
}
