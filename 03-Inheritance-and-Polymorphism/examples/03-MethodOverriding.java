class Vehicle
{
    void move()
    {
        System.out.println("Vehicle moves");
    }
}

class Car extends Vehicle
{
    @Override
    void move()
    {
        System.out.println("Car drives");
    }
}

class MethodOverriding
{
    public static void main(String[] args)
    {
        Vehicle vehicle = new Vehicle();
        Vehicle referenceToCar = new Car();

        vehicle.move();
        referenceToCar.move();
    }
}
