package dev.zaid.jf.errors.kinds;

public class LogicError {
    static void main() {
        int[] readings = {21, 22};
        int sum = 0;
        for (int r : readings) {
            sum += r;
        }
        // double average = sum / readings.length;  int / int: the bug
        double average = (double) sum / readings.length;
        IO.println("average = " + average);
        IO.println("Logical error");
    }
}
