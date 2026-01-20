
import java.util.TreeMap;
import java.util.Set;

public class Class48FortyEight {

    public static <K, V> Set<K> getKeys(TreeMap<K, V> map) {
        return map.keySet();
    }

    public static void main(String[] args) {

        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);

        System.out.println("Before get keys: " + map);

        Set<String> keys = getKeys(map);

        System.out.println("After get keys:  " + keys);
    }
}
