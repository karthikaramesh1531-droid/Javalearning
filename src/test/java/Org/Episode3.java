package Org;

public class Episode3 {
	
	public class TestMethod {

	    // Method that accepts a test name
	    public void runTest(String string) {
	        System.out.println("Running test: " + string);
	    }

	    public void main(String[] args) {
	        runTest("Login Test");
	        runTest("Logout Test");
	        runTest("Payment Test");
	    }
	}}