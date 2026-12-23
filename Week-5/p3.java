class Vehicle
{
    void start()
    {
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle
{
    void drive()
    {
        System.out.println("Car is being driven");
    }
}

class Bike extends Vehicle
{
    void ride()
    {
        System.out.println("Bike is being ridden");
    }
}

public class p3
{
    public static void main(String[] args)
    {
        Car c = new Car();
        Bike b = new Bike();

        System.out.println("Car Operations:");
        c.start();
        c.drive();

        System.out.println("\nBike Operations:");
        b.start();
        b.ride();
    }
}