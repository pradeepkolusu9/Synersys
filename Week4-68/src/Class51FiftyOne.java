
import java.util.TreeMap;

public class Class51FiftyOne {

    public static <K, V> void firstAndLastKey(TreeMap<K, V> map) {
        System.out.println("First key: " + map.firstKey());
        System.out.println("Last key:  " + map.lastKey());
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");

        System.out.println("Before fetch: " + map);

        System.out.println("After fetch:");
        firstAndLastKey(map);
    }
}
