package DSA;

public class PairsofTarget {
	
	public static void pairs(int arr[]) {
		int target = 6;
		for(int i =0; i<arr.length;i++) {
		for(int j = i+1; j< arr.length;j++) {
			if(arr[i]+arr[j]== target) {
				System.out.println("Pairs :" +  arr[i] +","+arr[j]);
			}
		}
		}
	}
	
	public static void main(String[] args) {
		int arr[]= {2,4};
		pairs(arr);
		
	}

}
