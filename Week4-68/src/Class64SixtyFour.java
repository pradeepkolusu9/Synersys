
import java.util.TreeMap;
import java.util.SortedMap;

public class Class64SixtyFour  {

    public static <K, V> SortedMap<K, V> range(
            TreeMap<K, V> map, K from, K to) {
        return map.subMap(from, to);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");

        System.out.println("Before range: " + map);

        SortedMap<Integer, String> result = range(map, 10, 30);

        System.out.println("After range:  " + result);
    }
}
