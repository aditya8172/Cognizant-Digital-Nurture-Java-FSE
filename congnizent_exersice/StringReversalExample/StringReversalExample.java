public class StringReversalExample {
    public static String reverse(String s) {
        return new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        String original = "Hello, World!";
        System.out.println("Original: " + original);
        System.out.println("Reversed: " + reverse(original));
    }
}
