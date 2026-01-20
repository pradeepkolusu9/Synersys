
import java.util.HashMap;
import java.util.Set;
import java.util.Map;

public class Class42FortyTwo  {

    public static <K, V> Set<Map.Entry<K, V>> entrySetView(HashMap<K, V> map) {
        return map.entrySet();
    }

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("A", 10);
        map.put("B", 20);

        System.out.println("Before entry set: " + map);

        Set<Map.Entry<String, Integer>> entries = entrySetView(map);

        System.out.println("After entry set:  " + entries);
    }
}
