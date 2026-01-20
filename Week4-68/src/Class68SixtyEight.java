
import java.util.TreeMap;

public class Class68SixtyEight {

    public static Integer leastKey(TreeMap<Integer, ?> map, int key) {
        return map.ceilingKey(key);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(10, "A");
        map.put(20, "B");

        System.out.println("Before search: " + map);

        Integer result = leastKey(map, 15);

        System.out.println("After search:  " + result);
    }
}
