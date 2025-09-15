//Selection sort
package DSA;

public class Selectio {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {2,5,6,3,9,5};
		int n = a.length;
		int min =0;
		for (int i = 0; i < n-1; i++) {
			min =i;
			for (int j = i+1; j <n; j++) {
				if(a[j]<a[min]) {
					min=j;
				}
			}
			if(min!=i) {
				int temp = a[min];
				a[min]=a[i];
				a[i]=temp;
			}
			}
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] +" ");
		}
		

	}

}
