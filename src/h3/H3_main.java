package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		int[] A = {10, 2, 9, -1, 1, 3, -6, 3, 5};
	    int[] sorted = mergeSort(A);
	    System.out.println(Arrays.toString(sorted));
	}
	public static int[] mergeSort(int[]A) {
		int n = A.length;
		if(n<=1) return A;
		int q = n/2;
		int[] linkeListe = Arrays.copyOfRange(A, 0, q);
		int[] rechteListe = Arrays.copyOfRange(A, q, n);
		linkeListe = mergeSort(linkeListe);
		rechteListe = mergeSort(rechteListe);
		return merge(linkeListe,rechteListe);
	
	}
	
	public static int[] merge(int[]A,int[]B) {
		int n = A.length+B.length;
		int[]M = new int[n];
		int i = 0;
		int j = 0;
		int k = 0;
		while(i<A.length&&j<B.length) {
			if(A[i]<=B[j]) {
				M[k]=A[i];
				i++;
			}else {
				M[k]=B[j];
				j++;
			}
			k++;
		}
		while(i<A.length) {
			M[k]=A[i];
			k++;
			i++;
		}
		while(j<B.length) {
			M[k]=B[j];
			k++;
			j++;
		}
		return M;
	}
}
