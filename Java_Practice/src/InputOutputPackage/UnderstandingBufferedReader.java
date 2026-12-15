// Package
package InputOutputPackage;

// Imports
import java.io.*;

//
public class UnderstandingBufferedReader {
    public static void main(String[] args) throws IOException {
        //
        InputStreamReader isr = new InputStreamReader(System.in);

        //
        BufferedReader br = new BufferedReader(isr);

        // Single line representation of above two
        BufferedReader br2 = new BufferedReader(new InputStreamReader(System.in));

        String name = br2.readLine();

        System.out.println("Name: " + name);
    }
}


/*
    1. Adarsh --> Input
    2. OS Buffer --> Converts the character to ASCII codes (65,101,...,...,...,...)
    3. System.in (InputStream) receives Bytes (ByteStream)
    4. InputStreamReader --> Converts stream of bytes to Stream of chars (A, d, a, r, s, h)
    5. BufferedReader --> readline() --> Adarsh --> stores in name
    6. Printing name --> Output = Adarsh
 */