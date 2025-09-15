package DSA;

public class Slide_window {
	
	public static void main(String[] args) {
		
		int arr[]= {1,2,3,2,1};
		Slide(arr, 3);
		
	}
	
	public static void Slide(int arr[], int k) {
		
		int max_sum =0;
		int window_sum = 0;
		int n = arr.length;
		for(int i = 0; i < k; i++) {
			window_sum += arr[i];
		}
		for(int i =k; i < n; i++) {
			window_sum  += arr[i]- arr[i-k];
			max_sum = Math.max(max_sum, window_sum);
			System.out.println(max_sum);
		}
	
	}
	

}
