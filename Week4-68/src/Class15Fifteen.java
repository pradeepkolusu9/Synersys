
import java.util.ArrayList;

public class Class15Fifteen  {

    public static <T> void printWithPosition(ArrayList<T> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println("Index " + i + ": " + list.get(i));
        }
    }

    public static void main(String[] args) {

        ArrayList<String> list = new ArrayList<>();
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");

        System.out.println("Before print:");
        printWithPosition(list);

        System.out.println("After print:");
        printWithPosition(list);
    }
}
