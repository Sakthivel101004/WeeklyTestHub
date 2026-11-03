package sectiond;

public class Developer extends Employee{
	
	String role;
	Developer(int empid, String name,String role) {
		super(empid, name);
		this.role=role;
	
	}

	void display(){
		super.display();
	
		System.out.println("role:" + role);
		
	}

}
