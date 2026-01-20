
import java.util.TreeMap;
import java.util.NavigableSet;

public class Class60Sixty{

    public static <K, V> NavigableSet<K> navigableKeys(TreeMap<K, V> map) {
        return map.navigableKeySet();
    }

    public static void main(String[] args) {

        TreeMap<String, Integer> map = new TreeMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 3);

        System.out.println("Before keys view: " + map);

        NavigableSet<String> keys = navigableKeys(map);

        System.out.println("After keys view:  " + keys);
    }
}
