
import java.util.HashMap;

public class Class37ThirtySeven  {

    public static <K, V> void removeAll(HashMap<K, V> map) {
        map.clear();
    }

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "A");
        map.put(2, "B");

        System.out.println("Before clear: " + map);

        removeAll(map);

        System.out.println("After clear:  " + map);
    }
}
