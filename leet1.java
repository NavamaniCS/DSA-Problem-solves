package DSA;

import java.util.HashMap;

public class leet1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HashMap<Integer , Integer> map = new HashMap();
		int a[]= {2,4,5,7,3,6};
		int target = 9;
		for (int i = 0; i < a.length; i++) {
			int c = target- a[i];
			if(map.containsKey(c)) {
				System.out.println(map.get(c)+","+i);
				return;
			}
			map.put(a[i+1], 3);
		}
		System.out.println("not paired");
		

	}

}
