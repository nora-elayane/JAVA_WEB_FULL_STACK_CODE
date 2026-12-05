package ex08_trace_execution;

public class TraceException {
    static void traiter(int[] t, int i, int d) {
        try {
            System.out.println("A");
            int r = t[i] / d;
            System.out.println("B " + r);
        } catch (ArithmeticException e) {
            System.out.println("C");
        } finally {
            System.out.println("D");
        }
        System.out.println("E");
    }
    public static void main(String[] args) {
        int[] t = {10, 20, 30};
        try {
            traiter(t, 1, 5);
            System.out.println("---");
            traiter(t, 0, 0);
            System.out.println("---");
            traiter(t, 3, 1);
            System.out.println("F");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("G");
        } finally {
            System.out.println("H");
        }
    }
}
