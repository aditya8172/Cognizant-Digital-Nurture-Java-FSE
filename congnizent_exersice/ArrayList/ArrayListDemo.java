public class ArrayListDemo {
    public static void main(String[] args) {
        java.util.ArrayList<String> list = new java.util.ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Cherry");
        System.out.println("ArrayList contents: " + list);
        System.out.println("First element: " + list.get(0));
    }
}
