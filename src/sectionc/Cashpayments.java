package sectionc;

public class Cashpayments implements Payments{

	@Override
	public void pay(double amount) {
		System.out.println("cash: "+amount);
		
	}

	
}
