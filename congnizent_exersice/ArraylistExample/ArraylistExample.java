public class ArraylistExample {
    public static void main(String[] args) {
        java.util.ArrayList<Integer> numbers = new java.util.ArrayList<>();
        for (int i = 1; i <= 5; i++) numbers.add(i);
        System.out.println("Numbers: " + numbers);
        numbers.remove(Integer.valueOf(3));
        System.out.println("After removing 3: " + numbers);
    }
}
