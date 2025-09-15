package DSA;

import java.util.HashMap;

import Week6.Hashmaps;

public class NonRepeat {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s= "navamani";
		char res = firstNon(s);
		if(res != 0) {
			System.out.println("First-Non  "+res);
		
		}else {
			System.out.println("Non repeateing Charcater");
		}
	}
		public static char firstNon(String s) {
			HashMap<Character, Integer> map = new HashMap<Character, Integer>();
			for(char c: s.toCharArray()) {
				map.put(c, map.getOrDefault(c, 0)+1);
			}
			for(char c: s.toCharArray()) {
				if(map.get(c)==1) {
					return c;
				}
			}
			return 0;
		}
}
