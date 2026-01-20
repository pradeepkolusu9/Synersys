
import java.util.HashMap;

public class Class43FortyThree {

    public static <K, V> V getValue(HashMap<K, V> map, K key) {
        return map.get(key);
    }

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Apple");
        map.put(2, "Banana");

        System.out.println("Before get: " + map);

        String value = getValue(map, 2);

        System.out.println("After get:  " + value);
    }
}
