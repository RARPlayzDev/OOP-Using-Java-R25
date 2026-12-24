public class ProgramStructure
{
    public static void main(String[] args)
    {
        String message = createGreeting("Java learner");
        System.out.println(message);
    }

    private static String createGreeting(String name)
    {
        return "Welcome, " + name + "!";
    }
}
