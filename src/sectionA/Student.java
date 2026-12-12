// use encapsulation because it is used to hiding the data

package sectionA;

 class Student {
	
	private String Name;
	private int Age;
	private int Marks;
	
	public void setName(String Name) {
		
		this.Name=Name;
	}
	public String getName() {
		return Name;
	}
	
	public int getAge() {
		return Age;
	}
	public void setAge(int age) {
		Age = age;
	}
	
	public int getMarks() {
		return Marks;
	}
	public void setMarks(int marks) {
		Marks = marks;
	}
		
	public static void main(String []args) {
		
		Student S=new Student();
		S.setName("Sakthivel");
		S.setAge(22);
		S.setMarks(88);
		
		System.out.println(S.getName());
		System.out.println(S.getAge());
		System.out.println(S.getMarks());
		
		
	}
	

}
