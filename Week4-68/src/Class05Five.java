import java.util.ArrayList;

public class Class05Five{

    public static <T> ArrayList<T> extract(ArrayList<T> list, int start, int end) {
        return new ArrayList<>(list.subList(start, end));
    }

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("A");
        list.add("B");
        list.add("C");
        list.add("D");
        list.add("E");

        System.out.println("Original list: " + list);

        ArrayList<String> portion = extract(list, 1, 4);

        System.out.println("Extracted part: " + portion);
    }
}