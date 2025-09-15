package DSA;

public class MaxSubarray {
	
	private static int findMaxNonRepeatingSubstring(String str) {
		int start =0;
		int Length = str.length();
		int maxLength= 0;
		int []lastseen = new int[256];
		
		for(int i =0; i < Length; i++) {
			char currentChar = str.charAt(i);
			if(lastseen[currentChar]>= start) {
				start = lastseen[currentChar];
				
			}
			lastseen[currentChar]=i+1;
			maxLength=Math.max(maxLength,i- start+1);
		}
		return maxLength ;
		
	}
	
	

	public static void main(String[] args) {
		
//		System.out.println( findMaxNonRepeatingSubstring("assnndfdsf"));
		System.out.println(findMaxNonRepeatingSubstring("Navamani"));
		// TODO Auto-generated method stub

	}

}
