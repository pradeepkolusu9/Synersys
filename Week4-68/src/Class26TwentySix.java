
import java.util.TreeSet;

public class Class26TwentySix{

    public static <T> TreeSet<T> cloneSet(TreeSet<T> set) {
        return (TreeSet<T>) set.clone();
    }

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println("Before clone: " + set);

        TreeSet<Integer> cloned = cloneSet(set);

        System.out.println("After clone:  " + cloned);
    }
}
