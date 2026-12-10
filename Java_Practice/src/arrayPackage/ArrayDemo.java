package arrayPackage;

public class ArrayDemo{
    public static void main(String[] args) {

        // ===================================================================
        // 1D Array Demo:
        // ===================================================================

        int[] nums = new int[4];
        // int nums[] = new int[4]; // Also Supported in Java.
        int x = 101;
        System.out.println(nums[2]);

        for(int i = 0; i < nums.length ; i++){
            nums[i] = x;
            System.out.println("number at: " + i + " index is: "+ nums[i]);
            x++;
        }

            //  System.out.println(nums[4]); //Index out of bound exception will be thrown;

        // -------------------------------------------------------------------

        // ===================================================================
        // 2D Array Demo:
        // ===================================================================
            int[][] marks = new int[3][3];

            for(int i = 0; i < marks.length; i++){
                for (int j = 0; j < marks[i].length; j++){
                    marks[i][j] = 10;
                    System.out.print(" " + marks[i][j]);
                }
                System.out.println("");
            }

            // Different column Size for second array
            int[][] primes = new int[3][];
            primes[0] = new int[2];
            primes[1] = new int[3];
            primes[2] = new int[4];

            primes[1][0] = 4;
            System.out.print("Primes: " + primes[1]);
            //
        // -------------------------------------------------------------------

    }
}




