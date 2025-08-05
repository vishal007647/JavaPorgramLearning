package StringProgramms;

import java.util.BitSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class removeDuplicateCharacterfromString {

	public static void main(String[] args) {
		
		String input = "programming";

        // Use LinkedHashSet to preserve insertion order and remove duplicates
        Set<Character> chars = new LinkedHashSet <>();
        for (char ch : input.toCharArray()) {
            chars.add(ch);
        }

        // Build the result string from the set
        StringBuilder output = new StringBuilder();
        for (char ch : chars) {
            output.append(ch);
        }

        System.out.println("Original String: " + input);
        System.out.println("String after removing duplicate characters: " + output.toString());
	}

}
