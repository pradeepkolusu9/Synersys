
import java.util.HashSet;

public class Class21TwentyOne  {

    public static <T> boolean compare(HashSet<T> set1, HashSet<T> set2) {
        return set1.equals(set2);
    }

    public static void main(String[] args) {

        HashSet<Integer> set1 = new HashSet<>();
        set1.add(1);
        set1.add(2);
        set1.add(3);

        HashSet<Integer> set2 = new HashSet<>();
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
