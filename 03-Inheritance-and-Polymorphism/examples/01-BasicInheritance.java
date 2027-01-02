class Vehicle
{
    void start()
    {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle
{
    void openSunroof()
    {
        System.out.println("Sunroof opened");
    }
}

class BasicInheritance
{
    public static void main(String[] args)
    {
        Vehicle vehicle = new Vehicle();
        Car car = new Car();

        vehicle.start();
        car.start();
        car.openSunroof();
    }
}
