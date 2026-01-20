

import java.util.HashMap;
import java.util.Collection;

public class Class45FortyFive {

    public static <K, V> Collection<V> valuesView(HashMap<K, V> map) {
        return map.values();
    }

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        map.put(101, "Red");
        map.put(102, "Blue");
        map.put(103, "Green");

        System.out.println("Before values view: " + map);

        Collection<String> values = valuesView(map);

        System.out.println("After values view:  " + values);
    }
}
