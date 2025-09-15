package DSA;

import java.util.Scanner;

public class Concat1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner s = new Scanner(System.in);
		System.out.println("Enter the String1: ");
		String a = s.nextLine();
		System.out.println("Enter the String2: ");
		String b= s.nextLine();
		int length = Math.min(a.length(),b.length());
		StringBuilder result = new StringBuilder();
		for(int i=0;i<length;i++) {
			result.append(a.charAt(i));
			result.append(b.charAt(i));
			
		}
		if(a.length()>length) {
			result.append(a.substring(length));
			
		}else if(b.length()>length) {
			result.append(b.substring(length));
			
		}
		System.out.println("Concatenated Result : " +result.toString());
		

	}

}
