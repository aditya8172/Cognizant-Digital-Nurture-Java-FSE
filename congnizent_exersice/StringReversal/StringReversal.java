public class StringReversal {
    public static String reverseManual(String s) {
        char[] arr = s.toCharArray();
        int i = 0, j = arr.length - 1;
        while (i < j) {
            char t = arr[i]; arr[i] = arr[j]; arr[j] = t;
            i++; j--;
        }
        return new String(arr);
    }

    public static void main(String[] args) {
        String s = "OpenAI";
        System.out.println("Original: " + s);
        System.out.println("Reversed (manual): " + reverseManual(s));
        System.out.println("Reversed (StringBuilder): " + new StringBuilder(s).reverse().toString());
    }
}
