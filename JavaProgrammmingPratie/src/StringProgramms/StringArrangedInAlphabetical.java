package StringProgramms;

public class StringArrangedInAlphabetical {

	public static void main(String[] args) {
		
        String input = "programming";
        
        // Convert string to character array
        char[] chars = input.toCharArray();
        
        char temp;
        
        // Simple sorting logic
        for (int i = 0; i < chars.length; i++) {
            for (int j = i + 1; j < chars.length; j++) {
                if (chars[i] > chars[j]) {
                    // Swap chars[i] and chars[j]
                    temp = chars[i];
                    chars[i] = chars[j];
                    chars[j] = temp;
                }
            }
        }
        
        // Convert char array back to string for printing
        System.out.println("Alphabetically sorted characters: " + new String(chars));
	}

}
