interface Animal {
    void eat();

    default void sleep() {
        System.out.println("Animal is sleeping");
    }
}

interface Pet extends Animal {
    void play();

    default void display() {
        System.out.println("This is a pet animal");
    }
}

class Dog implements Pet {

    public void eat() {
        System.out.println("Dog is eating");
    }

    public void play() {
        System.out.println("Dog is playing");
    }
}

public class p4 {
    public static void main(String[] args) {
        Dog d = new Dog();

        d.eat();
        d.sleep();
        d.play();
        d.display();
    }
}