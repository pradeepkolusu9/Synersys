

import java.util.ArrayList;

public class Class02Two{

    public static <T> ArrayList<T> copy(ArrayList<T> source) {
        return new ArrayList<>(source);
    }

    public static void main(String[] args) {

        ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(20);
        list1.add(30);

        ArrayList<Integer> list2 = copy(list1);

        System.out.println("Original List : " + list1);
        System.out.println("Copied List   : " + list2);
    }
}