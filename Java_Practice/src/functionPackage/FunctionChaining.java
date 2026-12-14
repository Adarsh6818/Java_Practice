package functionPackage;

public class FunctionChaining {
    static void printA() {
        printB();
        System.out.println("Inside A");
    }

    static void printB() {
        printC();
        System.out.println("Inside B");
    }

    static void printC() {
        printD();
        System.out.println("Inside C");
    }

    static void printD() {
        System.out.println("Inside D");
    }


}

