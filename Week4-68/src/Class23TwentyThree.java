
import java.util.HashSet;

public class Class23TwentyThree{

    public static <T> void removeAll(HashSet<T> set) {
        set.clear();
    }

    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println("Before remove: " + set);

        removeAll(set);

        System.out.println("After remove:  " + set);
    }
}
