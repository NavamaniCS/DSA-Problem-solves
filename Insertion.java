//Insertion sort
package DSA;

public class Insertion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {3,6,1,5,7};
		int n = a.length;
		for (int i = 1; i < n; i++) {
			int key = a[i];
			int j= i-1;
			while(j>=0 && a[j]>key) {
				a[j+1]=a[j];
				j--;
			}
			a[j+1]=key;
//		System.out.println(a[j-1])
		}
		for(int i: a)
		System.out.print(i+" ");
		

	}

}
