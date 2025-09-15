//Bubble sort
package DSA;

public class Insertsot {


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a []= {5,7,8,3,6,9};
		int n= a.length;
		for(int i=0;i<n-1;i++) {
			for(int j =0; j<n-1-i;j++) {
				if(a[j]>a[j+1]) {
					int temp  = a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i]+" ");
		}
}
}

