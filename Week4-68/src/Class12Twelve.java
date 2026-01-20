
import java.util.ArrayList;

public class Class12Twelve{

    public static <T> void trim(ArrayList<T> list) {
        list.trimToSize();
    }

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>(20);
        list.add("A");
        list.add("B");
        list.add("C");

        System.out.println("Before trim: " + list);

        trim(list);

        System.out.println("After trim:  " + list);
    }
}
