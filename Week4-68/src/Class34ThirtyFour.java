
import java.util.TreeSet;

public class Class34ThirtyFour {

    public static Integer removeFirst(TreeSet<Integer> set) {
        return set.pollFirst();
    }

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println("Before remove first: " + set);

        Integer removed = removeFirst(set);

        System.out.println("Removed element: " + removed);
        System.out.println("After remove first:  " + set);
    }
}
