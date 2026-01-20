
import java.util.TreeSet;

public class Class27TwentySeven  {

    public static int count(TreeSet<?> set) {
        return set.size();
    }

    public static void main(String[] args) {

        TreeSet<String> set = new TreeSet<>();
        set.add("A");
        set.add("B");
        set.add("C");

        System.out.println("Before count: " + set);

        int size = count(set);

        System.out.println("After count:  " + size);
    }
}
