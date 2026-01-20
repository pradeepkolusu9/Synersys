package iterate;
import java.util.*;
import java.util.PriorityQueue;

public class QUEEE {
	public static void main(String[] args) {
		Queue<String> q = new PriorityQueue<>();
		q.add("Lana");
		//q.add(1);
		q.add("weekend");
		//q.add(2);
		q.add("Young and Beautiful");
		//q.add(13);
		System.out.println(q+"---->>>>>");
		Iterator itr = q.iterator();

		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		/*for(Object a:q)
		{
			System.out.println(a);
		}*/
		System.out.println(q.poll());
		System.out.println(q);
		
	}
}
