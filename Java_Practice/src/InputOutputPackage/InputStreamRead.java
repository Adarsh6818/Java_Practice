// Package Description
package InputOutputPackage;

// Imports
import java.io.IOException;

// Class with Main Function
public class InputStreamRead {
    public static void main (String[] args) throws IOException {
        int x = System.in.read(); // only reads 1 Byte at a time.

        System.out.println((char)x); // Only prints a single character.
    }

}
