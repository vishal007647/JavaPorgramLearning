package StringProgramms;

public class removeSpecialCharacters {

	public static void main(String[] args) {
		
		String input = "Hello@World! This is #Java123.";

        // Replace all non-alphanumeric characters with empty string
        String cleaned = input.replaceAll("[^a-zA-Z0-9]", "");

        System.out.println("Original String: " + input);
        System.out.println("String after removing special characters: " + cleaned+ " ");
	}

}
