package Drive;

import java.util.Scanner;

import db.GenerateBill;
import db.addDish;
import db.calTo;
import db.delDish;
import db.sortBy;

public class Driver {
	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);	
		System.out.println("-------menu-------");
		System.out.println("1.addDish");
		System.out.println("2.removeDish");
		System.out.println("3.search");
		System.out.println("4.sortByprice");
		System.out.println("5.calculateTotal");
		System.out.println("6.generatebill");
		System.out.println("------------------");
		System.out.println("Enter the choice:");
		int choice=sc.nextInt();
		switch(choice)
		{
			case 1:
				System.out.println("Enter the table no");
				int tb_n=sc.nextInt();
				System.out.println("Enter the dish id");
				int d_id=sc.nextInt();
				System.out.println("Enter the qunatity");
				int q_no=sc.nextInt();
				new addDish().ad(tb_n, d_id, q_no);
				break;
			case 2:
				System.out.println("Enter the table no");
				int tb_n1=sc.nextInt();
				System.out.println("Enter the dish id");
				int d_id1=sc.nextInt();
				new delDish().dt(tb_n1, d_id1);
				break;
			case 3:
				break;
			case 4:
				System.out.println("Enter the min value ");
				int min = sc.nextInt();
				System.out.println("Enter the max value ");
				int max = sc.nextInt();
				new sortBy().sortByPrice(min, max);
				break;
			case 5:
				System.out.println("Enter the table no");
				int t_no=sc.nextInt();
				new calTo().calculateTotal(t_no);
				break;
			case 6:
			    System.out.println("Enter the table no");
			    int t_no1 = sc.nextInt();
			    new GenerateBill().generateBill(t_no1);
			    break;
		}
		
	}
}
