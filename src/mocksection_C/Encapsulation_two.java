package mocksection_C;


public class Encapsulation_two {
	
	private String name;
	private int age;
	private String role;
	
	public void setname(String name) {
		this.name=name;
	}
	public String getname() {
		
		return name;
	}
	public void setage(int age) {
		this.age=age;
	}
	public int getage() {
		
		return age;
	}
	
	public void setrole(String role) {
		this.role=role;
	}
	public String getrole() {
		
		return role;
	}
	 public Encapsulation_two(String name,int age,String role){
		 this.name=name;
		 this.age=age;
		 this.role=role;
	 }
	public static void main(String args[]) {
		 Encapsulation_two  two=new Encapsulation_two("sakthi", 22,"admin");
		 two.setname("sakhtivel");
		System.out.println("Name :"+two.getname());
		 System.out.println("Age :"+two.getage());
		 System.out.println("Role :"+two.getrole());
		 
		 
		 
	}

}
