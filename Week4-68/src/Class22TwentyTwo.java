import java.util.HashSet;

public class Class22TwentyTwo{

    public static <T> void retainCommon(HashSet<T> set1, HashSet<T> set2) {
        set1.retainAll(set2);
    }

    public static void main(String[] args) {

        HashSet<String> set1 = new HashSet<>();
        set1.add("A");
        set1.add("B");
        set1.add("C");

        HashSet<String> set2 = new HashSet<>();
        set2.add("B");
        set2.add("C");
        set2.add("D");

        System.out.println("Before retain:");
        System.out.println("Set1: " + set1);
        System.out.println("Set2: " + set2);

        retainCommon(set1, set2);

        System.out.println("After retain:  " + set1);
    }
}
