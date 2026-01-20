
import java.util.TreeMap;
import java.util.Map;

public class Class50Fifty{

    public static <K, V> void greatestAndLeast(TreeMap<K, V> map) {
        Map.Entry<K, V> first = map.firstEntry();
        Map.Entry<K, V> last = map.lastEntry();

        System.out.println("Least entry:     " + first);
        System.out.println("Greatest entry: " + last);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "Ten");
        map.put(20, "Twenty");
        map.put(30, "Thirty");

        System.out.println("Before fetch: " + map);

        System.out.println("After fetch:");
        greatestAndLeast(map);
    }
}
