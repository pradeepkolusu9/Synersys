
import java.util.ArrayList;

public class Class11Eleven {

    public static boolean isEmpty(ArrayList<?> list) {
        return list.isEmpty();
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Before check: " + list);

        boolean result = isEmpty(list);

        System.out.println("After check:  " + result);
    }
}
