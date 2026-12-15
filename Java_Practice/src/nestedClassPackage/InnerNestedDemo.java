package nestedClassPackage;

public class InnerNestedDemo {
    public static void main(String[] args) {

        // Making an object of inner class
        OuterClass outer = new OuterClass();
        OuterClass.InnerClass inner = outer.new InnerClass();

        // Making object of inner class in a single line: When we don't want to use outer class reference object.
        // OuterClass.InnerClass inner2 = new OuterClass().new InnerClass();
    }
}

class OuterClass {

    class InnerClass{
        void greet() {
            System.out.println("Hello from inner nested class");
        }
    }
}