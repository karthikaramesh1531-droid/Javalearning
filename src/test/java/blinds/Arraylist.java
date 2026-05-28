package blinds;

import java.util.ArrayList;

public class Arraylist {
	
	public static void main(String[]arg) {
		
		ArrayList<String> tests= new ArrayList <>();
		
		tests.add("Login");
		tests.add("Logout");
		tests.add("Payment");
		
		System.out.println("All tests"+ tests);
		System.out.println("Total test"+ tests.size());
		System.out.println("Get value"+ tests.get(0));
		
		tests.remove("Logout");
		System.out.println("After remove"+ tests);
		
System.out.println("All "+tests.contains("login"));		
	}

}
