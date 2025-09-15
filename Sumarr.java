//Total of in the array element 
package DSA;

public class Sumarr {
	public static int sumarray(int a[]) {
		int total =0;
		for (int i = 0; i < a.length; i++) {
			total += a[i];
			System.out.println(total);
		}
		return total;
		
	
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = {3,5,3,2,5,7};
		System.out.println(sumarray(a));
	}

}
