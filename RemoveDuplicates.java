package DSA;

import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicates {
	
	public static void remove(String s) {
		
		StringBuilder result = new StringBuilder();
		Set<Character> seen = new HashSet<Character>();
		for(char c : s.toCharArray()) {
			if(!seen.contains(c)) {
				seen.add(c);
				result.append(c);
			}
		}
		System.out.println("Duplicates : "+ result.toString());
		
	}

	public static void main(String[] args) {
		remove("aaaaabbbbbbcccdde");
		
		// TODO Auto-generated method st
	}

}
