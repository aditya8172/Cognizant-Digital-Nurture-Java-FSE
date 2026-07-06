public class PalindromeChecker {
    public static boolean isPalindrome(String s) {
        String cleaned = s.replaceAll("\\W", "").toLowerCase();
        return new StringBuilder(cleaned).reverse().toString().equals(cleaned);
    }

    public static void main(String[] args) {
        String[] examples = {"madam", "Racecar", "Hello"};
        for (String ex : examples) System.out.println(ex + " -> " + isPalindrome(ex));
    }
}
