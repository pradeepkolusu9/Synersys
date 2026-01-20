package comparable;

import java.util.Arrays;

public class Drive {

	Iphone[] i = {new Iphone("ios 19.11",19,23),new Iphone("ios 29.11",29,27),new Iphone ("ios 132.11",13,13)};
	public static void main(String[] args) {
		
		Drive d = new Drive();
		d.byName();
		System.out.println("=======================-------------------------------------->>>");
		d.byVr();
	}
	public void byName()
	{
		Arrays.sort(i,new vname());
		for(Iphone i1:i)
		{
			System.out.println(i1);
			
		}
	}
	public void byVr()
	{
		Arrays.sort(i,new versions());
		for(Iphone i1:i)
		{
			System.out.println(i1);
		}
	}

}
