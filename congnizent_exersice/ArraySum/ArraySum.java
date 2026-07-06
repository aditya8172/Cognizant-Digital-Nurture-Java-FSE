public class ArraySum {
    public static int sum(int[] arr) {
        int s = 0;
        for (int v : arr) s += v;
        return s;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 3, 4, 5};
        System.out.println("Array: java.util.Arrays.toString(values) = " + java.util.Arrays.toString(values));
        System.out.println("Sum = " + sum(values));
    }
}
