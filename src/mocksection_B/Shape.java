package mocksection_B;

public class Shape {
public void calculateArea() {
	System.out.println("area in parent class");
}
public static void main(String[]args) {
	
	Shape one=new Rectangle();
	one.calculateArea();
	Shape two=new Cricle();
	two.calculateArea();
}
}

