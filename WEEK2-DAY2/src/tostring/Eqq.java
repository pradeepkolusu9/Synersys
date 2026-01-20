package tostring;

import java.util.Objects;

public class Eqq {
	String brand;
	public Eqq(String brand)
	{
		super();
		this.brand=brand;
	} 
	
	@Override
	public String toString() {
		return "[brand=" + brand + "]";
	}
	@Override
	public int hashCode()
	{
		return Objects.hash(brand);
	}

	
	@Override
	public boolean equals(Object obj)
	{
		if(this==obj)
			return true;
		if(obj==null)
			return false;
		if(getClass()!=obj.getClass())
			return false;
		//Class name obj = downcast(cast) object
		Eqq o = (Eqq)obj;
		return Objects.equals(brand, o.brand);
			
	}
	public static void main(String[] args) {
		Eqq e = new Eqq("Rum");
		Eqq e2= new Eqq("Rum");
		Eqq e3=e;
		System.out.println(e+"2"+e2);
		System.out.println(e==e2);
		System.out.println(e3==e);
		System.out.println(e2.hashCode()==e3.hashCode());
		
		
		
	}

}
