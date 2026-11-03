package sectionc;

public class Creditcard implements Payments{

	@Override
	public void pay(double amount) {
		System.out.println("card :" +amount);
		
	}

}
