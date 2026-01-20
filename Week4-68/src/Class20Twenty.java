import java.util.HashSet;
import java.util.ArrayList;

public class Class20Twenty {

    public static <T> ArrayList<T> toArrayList(HashSet<T> set) {
        return new ArrayList<>(set);
    }

    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();
        set.add("One");
        set.add("Two");
        set.add("Three");

        System.out.println("Before conversion: " + set);

        ArrayList<String> list = toArrayList(set);

        System.out.println("After conversion:  " + list);
    }
}
