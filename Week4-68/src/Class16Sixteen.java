
import java.util.HashSet;

public class Class16Sixteen{

    public static <T> void empty(HashSet<T> set) {
        set.clear();
    }

    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();
        set.add("A");
        set.add("B");
        set.add("C");

        System.out.println("Before empty: " + set);

        empty(set);

        System.out.println("After empty:  " + set);
    }
}
