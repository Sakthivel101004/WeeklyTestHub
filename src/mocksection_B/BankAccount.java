package mocksection_B;

public class BankAccount {
	private String account_no;
	private String  holder_name;
	private double balance;
	public BankAccount(String no,String name,double bal) {
		this.account_no=no;
		this.holder_name=name;
		this.balance=bal;
	}
	public void deposit(double amt) {
		this.balance+=amt;
		
	}
	public void withdraw(double amt) {
		this.balance-=amt;
	}
	public void display() {
		System.out.println("account_no: "+account_no);
		System.out.println("holder_name: "+ holder_name);
		System.out.println("Balance: "+balance);
	}
public static void main(String args[]) {
	
	BankAccount account=new BankAccount("1234ABC","sakhti",5000);
	account.deposit(5000);
	account.withdraw(1000);
	account.display();
}
}
