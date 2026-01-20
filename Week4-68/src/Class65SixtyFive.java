
import java.util.TreeMap;
import java.util.NavigableMap;

public class Class65SixtyFive {

    public static <K, V> NavigableMap<K, V> greaterOrEqual(
            TreeMap<K, V> map, K key) {
        return map.tailMap(key, true);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");

        System.out.println("Before portion: " + map);

        NavigableMap<Integer, String> result = greaterOrEqual(map, 20);

        System.out.println("After portion:  " + result);
    }
}
