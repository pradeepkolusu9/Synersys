package collection;
import java.util.*;
public class Listex {

	public static void main(String[] args) {
		List<Integer> l = new ArrayList<Integer>();
		l.add(1);
		l.add(2);
		l.add(3);
		l.add(4);
		l.add(56);
		l.add(69);
		for(int i=0;i<l.size();i++)
		{
			System.out.println(l.get(i));
			
		}
		/*System.out.println("for each");
		for(int l1:l)
		{
			System.out.println(l1);
		}*/
		l.addAll(l);
		l.set(4, 530);
		System.out.println(l);
		l.remove(5);
		l.removeAll(l);
		System.out.println(l);
		System.out.println(l.contains(530));
		int[] arr = {10,20,30};
		ArrayList a= new ArrayList<>();
		//a.addAll(arr);
		Listex x= new Listex();
		System.out.println(x);
		
		
		
	}
}
