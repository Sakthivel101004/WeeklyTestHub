package mocksection_D;

public interface Greeting {
 abstract void message();
 
 public static void main(String args[]) {
	 Greeting greet=()->System.out.println("welcome");
	 greet.message();
	 }
 
}

