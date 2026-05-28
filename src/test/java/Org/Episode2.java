package Org;

public class Episode2 {

	public static void main(String[] args) {
		
		boolean success = true;
		if(success==true) {
			System.out.println("test passed");
			
		}else {
			System.out.println("test failed");
			
			
		}
		
		int Grade = 75;
		
		if (Grade>=90) {
			
			System.out.println("Grade A");
			
		}else if
			(Grade>=75){
				System.out.println("Grade B");
				
			}else {
				System.out.println("Grade C");
		
			
			}

	//For loop contact 
		
	for (int i=1;i<=5;i++) {
		System.out.println("Running #1"+i);
		
			
		}
		
	// While loop 
	
	int attempt = 1;
	
	while (attempt <=3) {
		System.out.println("attempt #"+ attempt);
		attempt++;
	}
	
int num=1 ;
	
	do {
		System.out.println("num =#"+num );
	}while (num>=3);
	
	
	// Array simple

	String [] test = {"Login","Logout","received"};
	
	System.out.println(test[0]);
	System.out.println(test[1]);
	System.out.println(test[2]);
	
	
	// Array set automatically
	String [] test1 = {"Karthi", "Bharani", "Aarthi","Hema","Sathish"};
	
	for (int i=0; i<test1.length;i++ ) {
		System.out.println("Running"+test1[i]);
	}
	
	// Enhanced for loop 
	
	String[] test2 = {"Login", "logout", "Status"};
	
	for (String testw : test2) {
		System.out.println("Completed"+ testw);
		
	}

	

}
	
}
	
	
	

