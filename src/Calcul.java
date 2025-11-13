public class Calcul {
    // Returns true if n is even, false otherwise
    public static boolean isEven(int n) {
        System.out.println(" (devA)");
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println(isEven(4)); // Should print: true
    }
}