
import java.util.TreeMap;
import java.util.NavigableMap;

public class Class66SixtySix {

    public static <K, V> NavigableMap<K, V> greaterThan(
            TreeMap<K, V> map, K key) {
        return map.tailMap(key, false);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");

        System.out.println("Before portion: " + map);

        NavigableMap<Integer, String> result = greaterThan(map, 20);

        System.out.println("After portion:  " + result);
    }
}
