package collection;
import java.util.*;
public class Vec {
	public static void main(String[] args) {
		Vector<Integer> v = new Vector<>(10,5);
		v.add(1);
		v.add(2);
		v.add(3);
		v.add(4);
		v.add(5);
		v.add(6);
		v.add(7);
		System.out.println(v);
		System.out.println("size:::"+v.capacity());
		//System.out.println("size-->"+v.size());
		v.add(8);
		v.add(9);
		v.add(10);
		System.out.println("size-->"+v.size());
		v.add(11);
		System.out.println("size:::"+v.capacity());
	}

}
