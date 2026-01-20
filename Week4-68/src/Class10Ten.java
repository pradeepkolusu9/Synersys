import java.util.ArrayList;

public class Class10Ten {

    public static <T> void empty(ArrayList<T> list) {
        list.clear();
    }

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("Java");
        list.add("Python");
        list.add("C");

        System.out.println("Before empty: " + list);

        empty(list);

        System.out.println("After empty:  " + list);
    }
}