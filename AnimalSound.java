interface Animal {
    void sound();
}
class Dog implements Animal {
    public void sound() {
        System.out.println("Dog barks");
    }
}
class Cat implements Animal {
    public void sound() {
        System.out.println("Cat meows");
    }
}
public class AnimalSound {
    public static void main(String args[]) {
        Animal an;

        an = new Dog();
        an.sound();

        an = new Cat();
        an.sound();
    }
}
