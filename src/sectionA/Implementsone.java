package sectionA;

public class Implementsone extends Abstract {
	
	private String name;
	private double balance;
	private int pin;
	
	

	@Override
	void details(String name,double balance) {
		this.name=name;
		this.balance=balance;
		System.out.print("details: ");
		System.out.println("name: "+ name + "balance :"+ balance);
		
		
	}

	@Override
	void hide(int pin) {
		this.pin=pin;
		
		System.out.println("pin: *******");
		
		
		
	}
	
	

}
