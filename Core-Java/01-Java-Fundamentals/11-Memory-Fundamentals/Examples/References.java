class CounterBox
{
    int value;
}

public class References
{
    public static void main(String[] args)
    {
        CounterBox first = new CounterBox();
        CounterBox second = first;

        first.value = 25;

        System.out.println("Value through first reference: " + first.value);
        System.out.println("Value through second reference: " + second.value);
        System.out.println("Both references identify the same object: " + (first == second));
    }
}
