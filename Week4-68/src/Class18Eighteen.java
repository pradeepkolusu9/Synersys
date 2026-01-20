import java.util.HashSet;

public class Class18Eighteen {

    public static <T> HashSet<T> cloneSet(HashSet<T> set) {
        return (HashSet<T>) set.clone();
    }

    public static void main(String[] args) {

        HashSet<String> set = new HashSet<>();
        set.add("Java");
        set.add("Python");

        System.out.println("Before clone: " + set);

        HashSet<String> cloned = cloneSet(set);

        System.out.println("After clone:  " + cloned);
    }
}
