package functionPackage;

public class OverloadDemo {
    public static int add(int a, int b) {
        return a + b;
    }

    public static int add(int a, int b, int c) {
        return a + b + c;
    }

    public static int add( double a, double b) {
        return (int)(a + b);
    }

    public static int add( int a, double b ){
        return (int)(b + a);
    }

    public static int add(double a, int b) {
        return (int) (a + b) ;
    }

    // this won't work and throws a compilation error

    // 1. Changing the return type only won't work
    //--------------------------------------------------
    //    public static double add(int a, int b){
    //        return a + b ;
    //    }
    //--------------------------------------------------

    // 2. changing the parameter orders if the type is same
    //--------------------------------------------------
    //    public static int add(int b, int a){
    //        return a + b ;
    //    }
    //--------------------------------------------------

}
