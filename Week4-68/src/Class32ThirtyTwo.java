
import java.util.TreeSet;

public class  Class32ThirtyTwo  {

    public static Integer greaterOrEqual(TreeSet<Integer> set, int value) {
        return set.ceiling(value);
    }

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(5);
        set.add(10);
        set.add(15);
        set.add(20);

        System.out.println("Before search: " + set);

        Integer result = greaterOrEqual(set, 15);

        System.out.println("After search:  " + result);
    }
}
