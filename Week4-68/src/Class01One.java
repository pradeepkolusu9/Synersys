import java.util.ArrayList;
import java.util.Collections;

public class Class01One
{
	public static void main(String[] args) {
		ArrayList<Integer> list = new ArrayList<>();
        list.add(5);
        list.add(2);
        list.add(9);
        list.add(1);
        Collections.sort(list);
        System.out.println("sorted list:"+list);
	}
}
