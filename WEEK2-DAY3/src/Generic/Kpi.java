package Generic;

import java.util.Objects;

public class Kpi<T>
{
	public T sales;
	public T revenue;
	public T profit;
	public Kpi(T sales,T revenue,T profit)
	{ 
		this.sales=sales;
		this.revenue= revenue;
		this.profit=profit;
		
	}
	@Override
	public String toString() {
		return "Kpi [sales=" + sales + ", revenue=" + revenue + ", profit=" + profit + "]";
	}
	/*@Override
	public int hashCode() {
		return Objects.hash(profit, revenue, sales);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Kpi other = (Kpi) obj;
		return Objects.equals(profit, other.profit) && Objects.equals(revenue, other.revenue)
				&& Objects.equals(sales, other.sales);
	}*/
	public static void main(String[] args) {
		Kpi k= new Kpi("kpi",3000.0f,12345.00);
		System.out.println(k);
	}
	
	
	
	

}
