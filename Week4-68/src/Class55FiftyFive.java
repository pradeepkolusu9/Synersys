
import java.util.TreeMap;
import java.util.SortedMap;

public class Class55FiftyFive{

    public static <K, V> SortedMap<K, V> lessThan(TreeMap<K, V> map, K key) {
        return map.headMap(key);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");
        map.put(40, "D");

        System.out.println("Before portion: " + map);

        SortedMap<Integer, String> result = lessThan(map, 30);

        System.out.println("After portion:  " + result);
    }
}
