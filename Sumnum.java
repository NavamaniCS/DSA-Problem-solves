//count the number of digits in integer
package DSA;

public class Sumnum {

	public static void countsum(int sum) {
		int count =0;
		while(sum !=0) {
			sum/=10;
			count++;
		}
		System.out.println("Total :"+ count);
		
	}
//	add the number
	public static void sumnum(int nums) {
		int sum =0;
		while(nums !=0) {
			int digit = nums %10;
			sum += digit;
			nums/=10;
		}
		System.out.println("SumNUm :"+ sum);
	}
//	reverse the number 
	public static void revnum(int num) {
		int rev = 0;
		while(num !=0) {
			int digit = num %10;
			rev = rev * 10 + digit;
			num /= 10;
			
		}
		System.out.println("Reversed num : "+ rev);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		countsum(12345678);
		revnum(98765432);
		sumnum(345);
	
	}

}

