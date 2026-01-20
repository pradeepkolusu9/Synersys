
import java.util.TreeMap;

public class Class46FortySix  {

    public static <K, V> boolean searchKey(TreeMap<K, V> map, K key) {
        return map.containsKey(key);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(1, "A");
        map.put(2, "B");
        map.put(3, "C");

        System.out.println("Before search: " + map);

        boolean result = searchKey(map, 2);

        System.out.println("After search:  " + result);
    }
}
