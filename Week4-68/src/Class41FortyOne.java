
import java.util.HashMap;

public class Class41FortyOne{

    public static <K, V> boolean containsValue(HashMap<K, V> map, V value) {
        return map.containsValue(value);
    }

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Python");

        System.out.println("Before check: " + map);

        boolean result = containsValue(map, "Java");

        System.out.println("After check:  " + result);
    }
}
