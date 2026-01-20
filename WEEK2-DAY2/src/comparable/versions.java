package comparable;

import java.util.Comparator;

public class versions implements Comparator{
	@Override
	public int compare(Object o1, Object o2) {
		Iphone v1 = (Iphone)o1;
		Iphone v2 = (Iphone)o2;
		if(v1.vr>v2.vr)
			return 1;
		else if(v1.vr<v2.vr)
			return -1;
			
		else
			return 0;
	}
}
