
import java.util.ArrayList;

public class Class14Fourteen{

    public static <T> void replaceSecond(ArrayList<T> list, T element) {
        list.set(1, element);
    }

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C");

        System.out.println("Before replace: " + list);

        replaceSecond(list, "Go");

        System.out.println("After replace:  " + list);
    }
}
