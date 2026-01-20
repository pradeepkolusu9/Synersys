package alambda;

interface ComputeInterface
{
	int compute(int a,int b);
}
public class lam
{
	public static void main(String[] args) {
		ComputeInterface add,sub,mul,div;
		add=(x,y)->{return(x+y);};
		sub=(x,y)->{return(x-y);};
		mul=(x,y)->{return(x*y);};
		div=(x,y)->{return(x/y);};
		System.out.println("addition of x and y"+add.compute(10, 20));
		System.out.println("Mul of x and y"+sub.compute(10, 20));
		System.out.println(mul.compute(10, 20));
		System.out.println(div.compute(10, 20));
	}
}

