package sectionc;

public class Bankaccount {
	private int accountnumber;
	private double balance;
	
	Bankaccount (int accountnumber,double balance){
		this.accountnumber=accountnumber;
		this.balance=balance;
	}
	
	void deposit(double amt){
		if(amt>0) {
			balance+=amt;
		}
		
	}
	void withdraw(double amt) {
		if(amt>0 && balance>=amt) {
			balance-=amt;
		}
		
	}
	
	
	void display() {
		System.out.println("account no:"+ accountnumber);
		System.out.println("balance :"+ balance);
	}
	

}
