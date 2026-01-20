import java.util.TreeSet;

public class Class25TwentyFive {

    public static <T> void firstAndLast(TreeSet<T> set) {
        System.out.println("First element: " + set.first());
        System.out.println("Last element:  " + set.last());
    }

    public static void main(String[] args) {

        TreeSet<String> set = new TreeSet<>();
        set.add("Apple");
        set.add("Banana");
        set.add("Mango");

        System.out.println("Before fetch: " + set);

        System.out.println("After fetch:");
        firstAndLast(set);
    }
}
