
import java.util.TreeMap;
import java.util.Map;

public class Class67SixtySeven {

    public static <K, V> Map.Entry<K, V> leastEntry(
            TreeMap<K, V> map, K key) {
        return map.ceilingEntry(key);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");

        System.out.println("Before search: " + map);

        Map.Entry<Integer, String> entry = leastEntry(map, 15);

        System.out.println("After search:  " + entry);
    }
}
