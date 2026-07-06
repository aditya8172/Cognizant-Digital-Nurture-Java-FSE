import java.util.Scanner;

public class SimpleCalculator {
    public static double add(double a, double b) { return a + b; }
    public static double sub(double a, double b) { return a - b; }
    public static double mul(double a, double b) { return a * b; }
    public static double div(double a, double b) { return a / b; }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: "); double a = sc.nextDouble();
        System.out.print("Enter second number: "); double b = sc.nextDouble();
        System.out.println("Add: " + add(a,b));
        System.out.println("Sub: " + sub(a,b));
        System.out.println("Mul: " + mul(a,b));
        System.out.println("Div: " + (b != 0 ? div(a,b) : Double.NaN));
        sc.close();
    }
}
