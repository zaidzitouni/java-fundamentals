package dev.zaid.jf.errors.kinds;

public class RuntimeError {
    static void main() {
        int[] readings = {17, 21, 25};
        IO.println("first: " + readings[0]);
        IO.println("second: " + readings[1]);
        IO.println("third: " + readings[2]);
        // IO.println("fourth: " + readings[3]);    compiles, but fails when run
        IO.println("Runtime error");
    }
}
