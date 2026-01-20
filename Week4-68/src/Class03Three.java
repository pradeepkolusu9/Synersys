
import java.util.ArrayList;
import java.util.Collections;

public class Class03Three{

    public static <T> void shuffle(ArrayList<T> list) {
        Collections.shuffle(list);
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        list.add(4);
        list.add(5);

        System.out.println("Before shuffle:" + list);

        shuffle(list);

        System.out.println("After shuffle:  " + list);
    }
}