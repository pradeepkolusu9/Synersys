
import java.util.TreeMap;
import java.util.Map;

public class Class62SixtyTwo  {

    public static <K, V> Map.Entry<K, V> removeGreatest(TreeMap<K, V> map) {
        return map.pollLastEntry();
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");

        System.out.println("Before remove: " + map);

        Map.Entry<Integer, String> entry = removeGreatest(map);

        System.out.println("Removed entry: " + entry);
        System.out.println("After remove:  " + map);
    }
}
