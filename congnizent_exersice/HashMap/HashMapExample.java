import java.util.HashMap;
import java.util.Map;

public class HashMapExample {
    public static void main(String[] args) {
        Map<String, Integer> counts = new HashMap<>();
        String[] items = {"apple", "banana", "apple", "orange", "banana", "apple"};
        for (String it : items) counts.put(it, counts.getOrDefault(it, 0) + 1);
        System.out.println("Counts: " + counts);
        // iterate
        for (Map.Entry<String, Integer> e : counts.entrySet()) {
            System.out.println(e.getKey() + " -> " + e.getValue());
        }
    }
}
