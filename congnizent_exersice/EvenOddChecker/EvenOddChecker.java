import java.util.Scanner;

public class EvenOddChecker {
    public static boolean isEven(int n) {
        return n % 2 == 0;
    }

    public static void main(String[] args) {
        int[] samples = {1, 2, 3, 4, 10, 15};
        for (int v : samples) {
            System.out.println(v + " is " + (isEven(v) ? "Even" : "Odd"));
        }
        // optional interactive
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number (or blank to exit): ");
        if (sc.hasNextInt()) {
            int n = sc.nextInt();
            System.out.println(n + " -> " + (isEven(n) ? "Even" : "Odd"));
        }
        sc.close();
    }
}
