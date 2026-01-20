package Opps;

public class BankAccount {
	private long acno;
	private int balance=1000;
	int amount;
	
	
	public int getBalance() {
		return balance;
	}
	public void setBalance(int amount) {
		
		this.balance = balance+amount;
		
	}
	void method(int amount)
	{	
	}
	public static void main(String[] args) {
		BankAccount b= new BankAccount();
		b.setBalance(500);
		System.out.println(b.getBalance());
	}
	
	
	
	
	

}
