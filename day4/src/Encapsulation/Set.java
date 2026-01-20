package Encapsulation;

public class Set {
	public static void main(String[] args) {
		encap e = new encap();
		System.out.println(e.getName());
		e.setAcc_no(1100452436);
		System.out.println("This is acc no:"+e.getAcc_no());
		e.setBal(100000);
		System.out.println("acc no"+e.getAcc_no());
	}
}
