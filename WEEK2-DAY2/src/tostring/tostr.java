package tostring;

public class tostr {
	float r;
	float b=3.14f;
	public tostr(float r)
	{
		this.r=r*r*b;
	}
	@Override
	public String  toString()
	{
		return "radius is:"+this.r;
		
	}
	
	public static void main(String[] args) {
		tostr t = new tostr(5);
		System.out.println(t);
	}
}
