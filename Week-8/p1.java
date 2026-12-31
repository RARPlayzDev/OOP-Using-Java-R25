public class p1 {
    public static void main(String[] args) {

        Thread t = Thread.currentThread();

        System.out.println("Current Thread: " + t);
        System.out.println("Thread Name: " + t.getName());
        System.out.println("Thread Priority: " + t.getPriority());

        t.setName("MyMainThread");
        t.setPriority(7);

        System.out.println("\nAfter Changing Details:");
        System.out.println("Thread Name: " + t.getName());
        System.out.println("Thread Priority: " + t.getPriority());
    }
}