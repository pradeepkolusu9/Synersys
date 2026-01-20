
import java.util.TreeSet;

public class Class36ThirtySix{

    public static <T> boolean removeElement(TreeSet<T> set, T element) {
        return set.remove(element);
    }

    public static void main(String[] args) {

        TreeSet<Integer> set = new TreeSet<>();
        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println("Before remove: " + set);

        boolean result = removeElement(set, 20);

        System.out.println("Removed? " + result);
        System.out.println("After remove:  " + set);
    }
}
