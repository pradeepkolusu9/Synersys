import java.util.ArrayList;

public class Class06Six {

    public static <T> boolean compare(ArrayList<T> list1, ArrayList<T> list2) {
        return list1.equals(list2);
    }

    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(1);
        list1.add(2);
        list1.add(3);

        ArrayList<Integer> list2 = new ArrayList<>();
        list2.add(1);
        list2.add(2);
        list2.add(3);

        System.out.println("List 1: " + list1);
        System.out.println("List 2: " + list2);

        boolean result = compare(list1, list2);

        System.out.println("After comparison: " + result);
    }
}