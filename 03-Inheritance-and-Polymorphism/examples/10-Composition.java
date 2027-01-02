interface Engine
{
    void start();
}

class PetrolEngine implements Engine
{
    @Override
    public void start()
    {
        System.out.println("Petrol engine started");
    }
}

class ElectricEngine implements Engine
{
    @Override
    public void start()
    {
        System.out.println("Electric engine started");
    }
}

class Car
{
    private Engine engine;

    Car(Engine engine)
    {
        this.engine = engine;
    }

    void start()
    {
        engine.start();
        System.out.println("Car is moving");
    }
}

class Composition
{
    public static void main(String[] args)
    {
        Car petrolCar = new Car(new PetrolEngine());
        petrolCar.start();

        Car electricCar = new Car(new ElectricEngine());
        electricCar.start();
    }
}
