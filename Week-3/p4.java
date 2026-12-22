import java.util.Scanner;

class ThisFinalizeDemo
{
    String name;

    ThisFinalizeDemo(String name)
    {
        this.name = name;
    }

    void display()
    {
        System.out.println("Name: " + this.name);
    }

    @Override
    @SuppressWarnings("removal")
    protected void finalize() throws Throwable
    {
        System.out.println("finalize() called for " + name);
        super.finalize();
    }
}

public class p4
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a name: ");
        ThisFinalizeDemo object = new ThisFinalizeDemo(sc.nextLine());
        object.display();
        sc.close();

        object = null;
        System.gc();
    }
}
