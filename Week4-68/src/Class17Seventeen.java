
import java.util.HashSet;

public class Class17Seventeen {

    public static boolean isEmpty(HashSet<?> set) {
        return set.isEmpty();
    }

    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();

        System.out.println("Before check: " + set);

        boolean result = isEmpty(set);

        System.out.println("After check:  " + result);
    }
}
