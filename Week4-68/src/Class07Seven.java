import java.util.ArrayList;
import java.util.Collections;

public class Class07Seven {

    public static <T> void swap(ArrayList<T> list, int i, int j) {
        Collections.swap(list, i, j);
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Before swap: " + list);

        swap(list, 1, 3);

        System.out.println("After swap:  " + list);
    }
}