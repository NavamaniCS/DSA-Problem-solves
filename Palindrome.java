package DSA;

public class Palindrome {
    static boolean isPalindrome(String s) {
        int left = 0;
        int right = 0;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right-1-left)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }

    public static void main(String[] args) {
        String test = "madam";

        if (isPalindrome(test)) {
            System.out.println(test + " is a palindrome.");
        } else {
            System.out.println(test + " is not a palindrome.");
        }
    }
}
