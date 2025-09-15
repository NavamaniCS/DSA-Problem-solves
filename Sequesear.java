//find the index through get the values
package DSA;

import java.util.Arrays;

public class Sequesear {
	public static int seque(int a[],int b) {
		for (int i = 0; i < a.length; i++) {
			if(b==a[i]) {
				return i;
			}
	
		}
		return b-1;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {4,5,3,6,7};
		int b= 3;
		System.out.println(Arrays.toString(a));
		System.out.println(seque(a, b));
		
	}

}
