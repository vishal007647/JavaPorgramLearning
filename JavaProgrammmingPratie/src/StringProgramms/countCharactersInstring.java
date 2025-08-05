package StringProgramms;

public class countCharactersInstring {

	public static void main(String[] args) {
		String input = "Hello World! 123";

        int letterCount = 0;
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            // Check if the character is a letter (a-z or A-Z)
            if ((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z')||(ch>='1')) {
                letterCount++;
            }
        }

        System.out.println("Input String: " + input);
        System.out.println("Number of letters: " + letterCount);
	}

}
