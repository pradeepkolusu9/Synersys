package MAPPING;

import java.util.HashMap;
import java.util.Map;

//import com.sun.tools.classfile.CharacterRangeTable_attribute.Entry;

public class Mapping {
	public static void main(String[] args) {
		HashMap<Integer, Object> m = new HashMap<Integer,Object>();
		m.put(123, "LANA");
		m.put(142, "Weekend");
		m.put(132, true);
		m.put(4 ,"Dulipa");
		m.putAll(m);
		
		System.out.println(m);
		m.put(123,34.00);
		System.out.println(m);
		System.out.println(m.get(123));
		System.out.println("=============================");
		System.out.println("Entry set is made"+ m.entrySet());
		System.out.println("=============================");
		System.out.println("Keys :"+m.keySet());
		System.out.println("=============================");
		System.out.println("Values"+m.values());
		m.replace(123, "praddy");
		System.out.println(m);
		m.replace(123, "praddy", "Kp");
		System.out.println(m);
		System.out.println(m.size());
		m.putIfAbsent(5, "aklca");
		System.out.println(m);
		
		
		
		
		
	}

}
