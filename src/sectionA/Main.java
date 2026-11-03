package sectionA;

public class Main {

	public static void main(String[] args) {
		
		
		Car car =new Car();
		car.speed();
		car.audicar();
		
		
		Calculator Calculator=new Calculator();
		Calculator.add(10,20);
		Calculator.add(10,20,30);
		Calculator.add(10.20,30.40);
		
		Displaychild display=new Displaychild();
		display.display();
		
		
		Abstract i=new Implementsone ();
		i.details("sakthive;", 4500.8908);
		i.hide(123456);
		

	}

}
