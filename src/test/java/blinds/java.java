package blinds;

public class java {
	
	public static void main (String[]args) {
	
	try {
		int a =10;
		int b=0;
		
		int result = (a/b);
		System.out.println("result"+ result);
		System.out.println("Error");
	} catch (ArithmeticException s) {
		System.out.println("Valid");
		
	}finally {
		System.out.println("Correct");
	}
		
	}

}
