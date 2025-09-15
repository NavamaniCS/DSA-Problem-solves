package DSA;

public class MinMax {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a []= {13,5,8,10,1,34,67};
		int min=a[0];
		int max=a[0];
		for (int i = 1; i < a.length; i++) {
			if(a[i]<min) {
				min=a[i];
			}
			if(a[i]>max) {
				max = a[i];
			}
		}
		 System.out.println("Min:" + min);
		 System.out.println("Max:" + max);
	}
}
