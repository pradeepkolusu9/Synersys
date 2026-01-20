package iterate;
import java.util.*;
public class iter {

	public static void main(String[] args) {
		List<Object> l = new ArrayList<>();
		l.add("lana");
		l.add(142);
		l.add(false);
		l.add(2.34f);
		l.add(143);
		System.out.println(l);
		Iterator<Object> itr = l.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		for(Object i:l)
		{
			System.out.println(i);
		}
		System.out.println("=-============");
		Set<Object> h = new HashSet<>();
		h.add("Summer time sadness ");
		h.add(143);
		h.add(false);
		h.add(2.00f);
		h.add(143);
		h.add("Hit songs");
		for(Object i:h)
		{
			System.out.println(i);
		}
		l.removeAll(l);
		System.out.println(l);
		
		

	}

}
