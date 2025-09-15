package DSA;

public class ZohoTest {
	
	public static void encode(String s) {
		int i =0;
		StringBuilder result = new StringBuilder();
		
		while(i<s.length()) {
			char c = s.charAt(i);
			i++;
			int count =0;
		while(i < s.length() && Character.isDigit(s.charAt(i))) {
			count = count * 10 + (s.charAt(i)-'0');
			i++;
		}
			
		}
		for (int j = 0; j < s.length(); j++) {
			result.append(j);
			System.out.println(result);
		}
	}
	
	
	public static void main(String[] args) {
	
		encode("a2b3c4");
	}

}
