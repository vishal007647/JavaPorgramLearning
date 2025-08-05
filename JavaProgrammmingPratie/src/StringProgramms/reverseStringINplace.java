package StringProgramms;

public class reverseStringINplace {

	public static void main(String[] args) {
		String input = "Vishal Mhaisane";

        // Manually split the string into words (no split() method if you want basic)
        // But assuming basic split() is allowed for simplicity
        String[] words = input.split(" ");

        // Reverse the words order
        String reversed = "";
        for (int i = words.length - 1; i >= 0; i--) {
            reversed += words[i];
            if (i != 0) {
                reversed += " ";  // add space between words
            }
        }

        System.out.println("Original String: " + input);
        System.out.println("Reversed words: " + reversed);
	}

}
