
import java.util.TreeMap;
import java.util.Comparator;

public class Class49FortyNine{

    public static TreeMap<Integer, String> sortWithComparator() {

        TreeMap<Integer, String> map =
                new TreeMap<>(Comparator.reverseOrder());

        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");

        return map;
    }

    public static void main(String[] args) {

        TreeMap<Integer, String> map = new TreeMap<>();
        map.put(1, "One");
        map.put(2, "Two");
        map.put(3, "Three");

        System.out.println("Before sort: " + map);

        TreeMap<Integer, String> sortedMap = sortWithComparator();

        System.out.println("After sort:  " + sortedMap);
    }
}
