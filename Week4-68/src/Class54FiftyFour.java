
import java.util.TreeMap;

public class Class54FiftyFour  {

    public static Integer greatestKey(TreeMap<Integer, ?> map, int key) {
        return map.floorKey(key);
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(5, "A");
        map.put(10, "B");
        map.put(20, "C");

        System.out.println("Before search: " + map);

        Integer result = greatestKey(map, 15);

        System.out.println("After search:  " + result);
    }
}
