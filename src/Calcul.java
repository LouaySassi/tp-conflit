public class Calcul {
    // Returns true if n is even, false otherwise
    public static boolean isEven(int n) {
<<<<<<< HEAD
        System.out.println(" (devA)");
=======
        System.out.println("Check pair number (devB)");
>>>>>>> devB
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        System.out.println(isEven(4)); // Should print: true
    }
}