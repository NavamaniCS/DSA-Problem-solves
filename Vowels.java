package DSA;

public class Vowels {
	
	public static void vowelss(String s) {
		
		int vowels = 0;
		int consonants = 0;
		s.toLowerCase();
		StringBuilder result = new StringBuilder();
		for(char c : s.toCharArray()) {
			if(c >='a' && c <= 'z') {
				if(c=='a'|| c=='e' || c =='i'|| c=='o'|| c== 'u') {
					vowels ++;
				}else {
					consonants++;
				}
			}
			
		}
		System.out.println("Vowels : "+ vowels);
		System.out.println(consonants);
	}
	
	public static void main(String[] args) {
		vowelss("aei");
	}

}
