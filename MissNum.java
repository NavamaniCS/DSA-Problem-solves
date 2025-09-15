//1. Find the missing number in an array
//n(n+1)/2 sum of the consecutive numbers
package DSA;

public class MissNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a []= {1,3,4,5};
		int n= a.length+1;
		int total =0;
		int sum = 0;
		int miss = 0;
		for (int i = 1; i <= n; i++) {
			total = total +i;
		}
		for (int i = 0; i < a.length; i++) {
			sum = sum + a[i];
		}
		
		miss = total-sum;
		System.out.println(total);
		System.out.println(sum);
		System.out.println(miss);
		
	}


}
