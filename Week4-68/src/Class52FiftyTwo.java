
import java.util.TreeMap;
import java.util.NavigableSet;

public class  Class52FiftyTwo{

    public static <K, V> NavigableSet<K> reverseKeys(TreeMap<K, V> map) {
        return map.descendingKeySet();
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");

        System.out.println("Before reverse: " + map);

        NavigableSet<Integer> reversedKeys = reverseKeys(map);

        System.out.println("After reverse:  " + reversedKeys);
    }
}
