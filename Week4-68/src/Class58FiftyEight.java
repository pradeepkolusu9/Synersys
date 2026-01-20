
import java.util.TreeMap;
import java.util.Map;

public class Class58FiftyEight  {

    public static <K, V> Map.Entry<K, V> greatestEntry(TreeMap<K, V> map, K key) {
        return map.lowerEntry(key);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");

        System.out.println("Before search: " + map);

        Map.Entry<Integer, String> entry = greatestEntry(map, 25);

        System.out.println("After search:  " + entry);
    }
}
