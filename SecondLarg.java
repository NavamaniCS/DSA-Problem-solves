package DSA;

public class SecondLarg {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int arr[]= {2,5,6,2,8,4,7};
		int first=0;
		int second=0;
		for (int i = 0; i < arr.length; i++) {
			if(arr[i] > first) {
				second = first;
				first = arr[i];
			}else if(arr[i] > second && arr[i] != first) {
				second=arr[i];
			}
		}
		System.out.println("Second number is :"+ second);
	}
}
