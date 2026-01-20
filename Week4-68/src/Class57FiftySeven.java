
import java.util.TreeMap;

public class Class57FiftySeven {

    public static Integer leastGreater(TreeMap<Integer, ?> map, int key) {
        return map.higherKey(key);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(5, "A");
        map.put(10, "B");
        map.put(15, "C");

        System.out.println("Before search: " + map);

        Integer result = leastGreater(map, 10);

        System.out.println("After search:  " + result);
    }
}
