
import java.util.HashMap;

public class Class40Forty{

    public static <K, V> boolean containsKey(HashMap<K, V> map, K key) {
        return map.containsKey(key);
    }

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 100);
        map.put("B", 200);

        System.out.println("Before check: " + map);

        boolean result = containsKey(map, "A");

        System.out.println("After check:  " + result);
    }
}
