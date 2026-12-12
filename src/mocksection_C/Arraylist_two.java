package mocksection_C;

import java.util.ArrayList;

public class Arraylist_two {
public static void main(String args[]) {
	
	ArrayList<String > list=new ArrayList<String>();
	list.add("Navalur");
	list.add("Pune");
	list.add("Chennai");
	list.add("Ooty");
	list.add("karaikudi");
	
	String city="karaikudi";
	
	if(list.contains(city)) {
		System.out.println("city present");
	}
	else {
		System.out.println("city not present");
	}
		
}
}
