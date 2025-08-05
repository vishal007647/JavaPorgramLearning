package selfNameStringProgramm;

import java.util.Arrays;

public class stringAnagramorNot {

	public static void main(String[] args) {
		
		String name1 ="fried".replaceAll("\\s+", "").toLowerCase();
		String name2 ="fired".replaceAll("\\s+", "").toLowerCase();
		
		char a1[]=name1.toCharArray();
		char a2[]=name2.toCharArray();
		
		Arrays.sort(a1);
		Arrays.sort(a2);
		
		if(Arrays.equals(a1, a2)) {
			System.out.println("anagram");
		}
		else {
			System.out.println("Not anagram");
		}
		
		
		
		
	}

}
