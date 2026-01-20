
import java.util.TreeSet;

public class Class28TwentyEight {

    public static <T> boolean compare(TreeSet<T> set1, TreeSet<T> set2) {
        return set1.equals(set2);
    }

    public static void main(String[] args) {

        TreeSet<Integer> set1 = new TreeSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);

        TreeSet<Integer> set2 = new TreeSet<>();
        set2.add(3);
        set2.add(2);
        set2.add(1);

        System.out.println("Before compare:");
        System.out.println("Set1: " + set1);
        System.out.println("Set2: " + set2);

        boolean result = compare(set1, set2);

        System.out.println("After compare: " + result);
    }
}
