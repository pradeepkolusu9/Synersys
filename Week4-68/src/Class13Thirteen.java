
import java.util.ArrayList;

public class Class13Thirteen  {

    public static <T> void increaseSize(ArrayList<T> list, int capacity) {
        list.ensureCapacity(capacity);
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        System.out.println("Before increase: " + list);

        increaseSize(list, 15);

        System.out.println("After increase:  " + list);
    }
}
