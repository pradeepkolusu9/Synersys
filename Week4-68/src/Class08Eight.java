import java.util.ArrayList;

public class Class08Eight   {

    public static <T> ArrayList<T> join(ArrayList<T> list1, ArrayList<T> list2) {
        ArrayList<T> result = new ArrayList<>(list1);
        result.addAll(list2);
        return result;
    }

    public static void main(String[] args) {

        ArrayList<String> list1 = new ArrayList<>();
        list1.add("A");
        list1.add("B");

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("C");
        list2.add("D");

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);

        ArrayList<String> joined = join(list1, list2);

        System.out.println("After join: " + joined);
    }
}