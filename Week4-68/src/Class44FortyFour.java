
import java.util.HashMap;
import java.util.Set;

public class Class44FortyFour  {

    public static <K, V> Set<K> keySetView(HashMap<K, V> map) {
        return map.keySet();
    }

    public static void main(String[] args) {

        HashMap<String, Integer> map = new HashMap<>();
        map.put("X", 100);
        map.put("Y", 200);

        System.out.println("Before key set: " + map);

        Set<String> keys = keySetView(map);

        System.out.println("After key set:  " + keys);
    }
}
