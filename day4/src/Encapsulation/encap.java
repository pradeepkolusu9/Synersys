package Encapsulation;

public class encap {
	public static final String name="lana";
	private long acc_no;
	private double bal;
	public encap()
	{
		super();
	}
	public encap(long acc_no, double bal) {
		super();
		this.acc_no = acc_no;
		this.bal = bal;
	}
	public encap(double bal) {
		super();
		this.bal = bal;
	}
	public encap(long acc_no) {
		super();
		this.acc_no = acc_no;
	}
	public static String getName() {
		return name;
	}
	public long getAcc_no() {
		return acc_no;
	}
	public void setAcc_no(long acc_no) {
		this.acc_no = acc_no;
	}
	public double getBal() {
		return bal;
	}
	public void setBal(double bal) {
		this.bal = bal;
	}
	
	
	
}
