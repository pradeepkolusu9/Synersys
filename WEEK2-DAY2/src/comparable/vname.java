package comparable;
import java.util.*;
public class vname  implements Comparator{
	@Override
	public int compare(Object o1, Object o2) {
		Iphone v1 = (Iphone)o1;
		Iphone v2 = (Iphone)o2;
		return v1.name.compareTo(v2.name);
		
	}

}
