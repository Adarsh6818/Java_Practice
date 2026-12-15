package nestedClassPackage;

public class AnonymousClassDemo {
    public static void main(String[] args) {
        Person p1 = new Guest();
        p1.greet();

        // Anonymous class : Used in special cases. If only once an action is needed
        Person p2 = new Guest() {
            @Override
            void greet() {
                System.out.println("Hello I am a guest from anonymous class");
            }
        };

        p2.greet();
    }
}

class Person {
    void greet() {
        System.out.println("Hello person");
    }
}

class Guest extends Person{
    @Override
    void greet() {
        System.out.println("Hi I am a guest");
    }
}
