package functionPackage;

public class RecursionDemo {
    public static int printSeries (int x) {
        if(x == 0) {
            return 0;
        }
        printSeries(x-1);
        System.out.print(x);
        return x;
    }
}
