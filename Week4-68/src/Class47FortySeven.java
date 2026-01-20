
import java.util.TreeMap;

public class Class47FortySeven {

    public static <K, V> boolean searchValue(TreeMap<K, V> map, V value) {
        return map.containsValue(value);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Java");
        map.put(20, "Python");

        System.out.println("Before search: " + map);

        boolean result = searchValue(map, "Java");

        System.out.println("After search:  " + result);
    }
}
