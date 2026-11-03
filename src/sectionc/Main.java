package sectionc;

public class Main {
	public static void main(String[]args) {
		Bankaccount Bankaccount =new Bankaccount(123456,1000);
		Bankaccount .deposit(1000);
		Bankaccount .withdraw(1000);
		Bankaccount .display();
		
		
		
		
		Payments p1 =new Upi();
		p1.pay(1000);
		Payments p2 =new Creditcard();
		p2.pay(4000);
		Payments p3 =new Cashpayments();
		p3.pay(6000);
		
	}

}
