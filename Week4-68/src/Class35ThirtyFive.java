
import java.util.TreeSet;

public class Class35ThirtyFive  {

    public static Integer removeLast(TreeSet<Integer> set) {
        return set.pollLast();
    }

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println("Before remove last: " + set);

        Integer removed = removeLast(set);

        System.out.println("Removed element: " + removed);
        System.out.println("After remove last:  " + set);
    }
}
