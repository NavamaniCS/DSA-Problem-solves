package DSA;

import java.util.HashMap;
import java.util.Map;

public class TwoSum {
	
	public static void TwoSums(int []nums, int target) {
		
		Map<Integer, Integer> map = new HashMap<Integer, Integer>();
		
		for(int i = 0; i < nums.length; i++) {
			int comp = target - nums[i];
			if(map.containsKey(comp)) {
				System.out.print(map.get(comp) +","+ i);
				return;
			}
			map.put(nums[i], i);
			
			
				
			}
		}
	
	
	public static void main(String[] args) {
		
		int nums[]= {2,5,2};
		
		TwoSums(nums, 7);
		
	}

}

