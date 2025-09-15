package DSA;

import java.util.Arrays;

public class Mergesort {
	
	    public static int[] mergeSortedArrays(int[] A, int[] B) {
	        int n = A.length, m = B.length;
	        int[] merged = new int[n + m];	        
	        int i = 0, j = 0, k = 0;

	        // Traverse both arrays
	        while (i < n && j < m) {
	            if (A[i] <= B[j]) {
	                merged[k++] = A[i++];  
	            } else {
	                merged[k++] = B[j++];
	            }
	        }

	        // Copy remaining elements from A
	        while (i < n) {
	            merged[k++] = A[i++];
	        }

	        // Copy remaining elements from B
	        while (j < m) {
	            merged[k++] = B[j++];
	        }

	        return merged;
	    }

	    public static void main(String[] args) {
	        int[] A = {1, 3, 5, 7};
	        int[] B = {2, 4, 6, 8};

	        int[] result = mergeSortedArrays(A, B);
	        System.out.println("Merged Array: " + Arrays.toString(result));
	    }
	}

