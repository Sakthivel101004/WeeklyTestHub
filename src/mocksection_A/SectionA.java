package mocksection_A;




public class SectionA {
	//1
	public void swap() {
		
		int a=10;
		int b=20;
		int temp=a;
		a=b;
		b=temp;
		System.out.println("a="+a);
		System.out.println("b="+b);
	}
	//leap year
	public void leap() {
	
		int year=2004;
		if(year%400==0 ||(year%4==0 && year%100!=0) ) {
			System.out.println("Given year "+year+" is leap year");
		}
		else {
			System.out.println("Given year "+year+" is not leap year");
		}
	}
	
	//multiplication table
	public void multi() {
		int N=5;
		for(int i=1;i<11;i++) {
			System.out.println(i+"*"+N+"="+i*N);
		}
	}
	//break and continue
	public void con() {
		for(int i=0;i<8;i++) {
			if(i==0) {
				continue;  //skip the current  iteration
			}
			System.out.println(i);
			if(i==5) {
				break; //terminate the loop immediately
			}
		}
	}
	public void count() {
		String name="sakthivel";
		int count=0;
		System.out.println(name.length());
		for(char ch:name.toCharArray()) {
			count++;
		}
		System.out.println("count"+count);
	}
	
	public static void main(String args[]) {
		SectionA  a=new SectionA();
		a.swap();
		a.leap();
		a.multi();
		a.con();
		a.count();
		
	}
}
