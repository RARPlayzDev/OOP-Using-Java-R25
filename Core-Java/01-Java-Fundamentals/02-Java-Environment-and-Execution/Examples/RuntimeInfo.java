public class RuntimeInfo
{
    public static void main(String[] args)
    {
        System.out.println("Java version: " + System.getProperty("java.version"));
        System.out.println("JVM: " + System.getProperty("java.vm.name"));
        System.out.println("Operating system: " + System.getProperty("os.name"));
    }
}
