package casting;

public class Down {

	public static void main(String[] args) {
//		upcasting p= new upcasting();
//		part2 c=(part2)p;
//		System.out.println(c.c+""+c.p);
		part2 p = new part2();
		upcasting u = p;// upcasting
		System.out.println("t===========t");
		System.out.println(u.c);
		System.out.println("============downcasting to use child class's p=========");
		part2 p2=(part2)u;
		System.out.println(p2.p+" is child class's");
		System.out.println(p2.c+" is parent class's");

	}
}
