class MyThread extends Thread {

    public void run() {
        for (int i = 1; i <= 5; i++) {
            System.out.println(getName() + " : " + i);
        }
    }
}

public class p4 {
    public static void main(String[] args) {

        MyThread t1 = new MyThread();

        t1.setName("Child Thread");

        t1.start();

        System.out.println("Is Thread Alive? " + t1.isAlive());

        try {
            t1.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Is Thread Alive? " + t1.isAlive());
        System.out.println("Main Thread Finished");
    }
}