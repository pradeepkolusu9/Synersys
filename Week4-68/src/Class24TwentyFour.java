
import java.util.TreeSet;
import java.util.NavigableSet;

public class Class24TwentyFour {

    public static <T> NavigableSet<T> reverseView(TreeSet<T> set) {
        return set.descendingSet();
    }

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(10);
        set.add(5);
        set.add(20);
        set.add(15);

        System.out.println("Before reverse view: " + set);

        NavigableSet<Integer> reversed = reverseView(set);

        System.out.println("After reverse view:  " + reversed);
    }
}
