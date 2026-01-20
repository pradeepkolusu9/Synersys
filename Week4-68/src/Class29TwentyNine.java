
import java.util.TreeSet;
import java.util.SortedSet;

public class Class29TwentyNine  {

    public static SortedSet<Integer> lessThanSeven(TreeSet<Integer> set) {
        return set.headSet(7);
    }

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(2);
        set.add(5);
        set.add(7);
        set.add(9);
        set.add(12);

        System.out.println("Before filter: " + set);

        SortedSet<Integer> result = lessThanSeven(set);

        System.out.println("After filter:  " + result);
    }
}
