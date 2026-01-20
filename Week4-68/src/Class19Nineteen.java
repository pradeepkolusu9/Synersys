import java.util.HashSet;

public class Class19Nineteen {

    public static Object[] toArray(HashSet<?> set) {
        return set.toArray();
    }

    public static void main(String[] args) {

        HashSet<Integer> set = new HashSet<>();
        set.add(10);
        set.add(20);
        set.add(30);

        System.out.println("Before conversion: " + set);

        Object[] array = toArray(set);

        System.out.print("After conversion:  ");
        for (Object o : array) {
            System.out.print(o + " ");
        }
    }
}

