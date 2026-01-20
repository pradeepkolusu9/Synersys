
import java.util.TreeMap;
import java.util.NavigableMap;

public class Class56FiftySix {

    public static <K, V> NavigableMap<K, V> portion(
            TreeMap<K, V> map, K key, boolean inclusive) {
        return map.headMap(key, inclusive);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");

        System.out.println("Before portion: " + map);

        NavigableMap<Integer, String> result = portion(map, 20, true);

        System.out.println("After portion:  " + result);
    }
}
