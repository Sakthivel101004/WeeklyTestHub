package sectiond;

public class Employee {
	int empid;
	String name;
	
	
	Employee(int empid,String name){
		this.empid=empid;
		this.name=name;
		
		
	}
	void display() {
		System.out.println("emp name:"+name+ "emp id: "+empid);
		
	}
	
	

}
