package DSA;

public class Test {
	
	public class PatternExample {
	    public static void star() {
	        int a = 4; 

	        for (int row = 0; row < a; row++) {
	            

	            for (int col = 0; col <= row; col++) {
	            	char c = (char) ('a' + col); 
	                System.out.print(c + " ");
	            }
	            System.out.println(); 
	        }
	    }

	   
	}

 
	String a = "HELLO WORLD";
	String b = "HELLO";
	public void display() {
		System.out.println(a==b);
	}
	
	public static void main(String[] args) {
		Test a1 = new Test();
		a1.display();
		PatternExample.star();
	}
}



