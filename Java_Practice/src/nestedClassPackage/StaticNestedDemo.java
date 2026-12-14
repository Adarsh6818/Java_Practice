package nestedClassPackage;

public class StaticNestedDemo {
    public static void main(String[] args) {
        // Outer class Object:
        Outer outer = new Outer();

        // How to make inner object:
        Outer.Inner inner = new Outer.Inner();
        Outer.Inner inner2 = new Outer.Inner(outer);

        // To acces inner class static members
        Outer.Inner.fun();

        // Access non-static functions of inner class through parameter.
        inner.fun2();
        inner.accessOuterNonStaticMember(outer);

        // Access non-static functions and members of outer class through constructor
        inner2.accessOuterNonStaticViaConstructor();

    }
}

    class Outer {

        int x = 10;
        static int y = 20;
        private final static String str = "Private String";

        static void greet() {
            System.out.println("Hello from outer static class");
        }

        void outerNonStaticMethod() {
            System.out.println("Outer Non Static Method has been called");
        }

        static class Inner {
            Outer outer;

            // Default Constructor
            Inner() {}

            // Parameterised constructor
            Inner(Outer outer) {
                this.outer = outer;
            }

            // Static method
            static void fun() {
                System.out.println("This is static function of inner class");
                System.out.println("y = " + y);
                System.out.println("str = " + str);
                greet();
                System.out.println();

            }

            // Non Static Method
            void fun2() {
                System.out.println("This is a normal function of inner class");
                System.out.println("y = " + y);
                System.out.println("str = " + str);
                System.out.println();
            }

            // Non-Static methods accessing non-static member of outer class
            void accessOuterNonStaticMember(Outer outer) {
                System.out.println("Demonstration of accessing non static member of outer class from static inner class");
                System.out.println("X:" + outer.x);
                outer.outerNonStaticMethod();
                System.out.println();
            }

            // Non-Static methods accessing non-static member of outer class with the help of constructor
            void accessOuterNonStaticViaConstructor() {
                System.out.println("Demonstration of accessing non static member of outer class from static inner class via constructor");
                System.out.println("X:" + outer.x);
                outer.outerNonStaticMethod();
                System.out.println();
            }
        }

    }





