package DSA;

import java.util.HashMap;

public class FreqofEle {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		  int[] arr = {1, 2, 2, 3, 3, 3,};
		  String s= "aab bccc";
	        HashMap<Integer, Integer> Map = new HashMap<>();
	        HashMap<Character, Integer> Smap = new HashMap<>();
	        if(s!=" ") {
	        for(char c : s.toCharArray()) {
	        	Smap.put(c, Smap.getOrDefault(c, 0) + 1);
	        }
	        }
	        for (int num : arr) {
	            Map.put(num, Map.getOrDefault(num, 0) + 1);
	        }

	        System.out.println(Map);
	        System.out.println(Smap);
	    }

	}
