package sectiond;

public class Manager extends Employee {
	
	String dept;
	
	Manager(int empid, String name,String dept) {
		super(empid, name);
		this.dept=dept;
		
	}

	void display(){
		super.display();
		System.out.println("department :"+dept);
		
		
	}

}
