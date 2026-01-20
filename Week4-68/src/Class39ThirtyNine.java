
import java.util.HashMap;

public class Class39ThirtyNine {

    public static <K, V> HashMap<K, V> shallowCopy(HashMap<K, V> map) {
        return (HashMap<K, V>) map.clone();
    }

    public static void main(String[] args) {

        HashMap<Integer, String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2, "Python");

        System.out.println("Before copy: " + map);

        HashMap<Integer, String> copied = shallowCopy(map);

        System.out.println("After copy:  " + copied);
    }
}
