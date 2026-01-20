import java.util.ArrayList;

public class Class09Nine {

    public static <T> ArrayList<T> cloneList(ArrayList<T> list) {
        return (ArrayList<T>) list.clone();
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println("Before clone: " + list);

        ArrayList<Integer> cloned = cloneList(list);
        System.out.println("After clone:  " + cloned);
    }
}
