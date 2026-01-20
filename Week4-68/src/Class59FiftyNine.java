
import java.util.TreeMap;

public class Class59FiftyNine  {

    public static Integer greatestLower(TreeMap<Integer, ?> map, int key) {
        return map.lowerKey(key);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");
        map.put(30, "C");

        System.out.println("Before search: " + map);

        Integer result = greatestLower(map, 20);

        System.out.println("After search:  " + result);
    }
}
