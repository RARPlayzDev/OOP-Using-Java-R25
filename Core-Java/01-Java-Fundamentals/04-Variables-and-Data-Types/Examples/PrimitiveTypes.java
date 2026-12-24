public class PrimitiveTypes
{
    public static void main(String[] args)
    {
        byte smallNumber = 12;
        short temperature = 24;
        int studentCount = 32;
        long worldPopulationEstimate = 8_000_000_000L;
        float percentage = 87.5F;
        double price = 19.99;
        char grade = 'A';
        boolean passed = true;
        String language = "Java";

        System.out.println("byte: " + smallNumber);
        System.out.println("short: " + temperature);
        System.out.println("int: " + studentCount);
        System.out.println("long: " + worldPopulationEstimate);
        System.out.println("float: " + percentage);
        System.out.println("double: " + price);
        System.out.println("char: " + grade);
        System.out.println("boolean: " + passed);
        System.out.println("String reference: " + language);
    }
}
