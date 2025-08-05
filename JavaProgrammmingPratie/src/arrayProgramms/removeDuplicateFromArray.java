package arrayProgramms;

import java.util.HashSet;
import java.util.Set;

public class removeDuplicateFromArray {

	public static void main(String[] args) {
		
		  int[] arr = {10, 20, 10, 30, 40, 20, 50};

	        Set<Integer> uniqueSet = new HashSet<>();
	        for (int num : arr) {
	            uniqueSet.add(num);  // HashSet automatically ignores duplicates
	        }

	        System.out.println("Array after removing duplicates:");
	        for (int num : uniqueSet) {
	            System.out.print(num + " ");
	        }
	}

}
