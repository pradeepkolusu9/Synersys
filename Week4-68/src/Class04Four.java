

import java.util.ArrayList;
import java.util.Collections;

public class Class04Four{

    public static <T> void reverse(ArrayList<T> list) {
        Collections.reverse(list);
    }

    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);

        System.out.println("Before reverse: " + list);

        reverse(list);

        System.out.println("After reverse:  " + list);
    }
}