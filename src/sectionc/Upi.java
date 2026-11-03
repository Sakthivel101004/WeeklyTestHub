package sectionc;

public class Upi implements Payments{

	@Override
	public void pay(double amount) {
		System.out.println("upi: "+amount);
		
	}

}
