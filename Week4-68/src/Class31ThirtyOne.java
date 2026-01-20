
import java.util.TreeSet;

public class Class31ThirtyOne {

    public static Integer lessOrEqual(TreeSet<Integer> set, int value) {
        return set.floor(value);
    }

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(5);
        set.add(10);
        set.add(15);
        set.add(20);

        System.out.println("Before search: " + set);

        Integer result = lessOrEqual(set, 12);

        System.out.println("After search:  " + result);
    }
}
