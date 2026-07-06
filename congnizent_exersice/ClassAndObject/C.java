public class C {
    private String name;
    private int value;

    public C(String name, int value) {
        this.name = name;
        this.value = value;
    }

    public void describe() {
        System.out.println("C{name='" + name + "', value=" + value + "}");
    }

    public static void main(String[] args) {
        C obj = new C("Sample", 42);
        obj.describe();
    }
}
