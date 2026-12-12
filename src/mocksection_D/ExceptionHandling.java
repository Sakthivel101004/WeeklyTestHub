package mocksection_D;

public class ExceptionHandling {
	public static void main(String args[]) {
		int a=50;
		int b=0;
		try{
			a=a/b;
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
		
	}

}
