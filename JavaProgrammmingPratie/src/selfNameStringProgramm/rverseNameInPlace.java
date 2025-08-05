package selfNameStringProgramm;

public class rverseNameInPlace {

	public static void main(String[] args) {
		
		String str = "Vishal Mhaisane";
        String[] words = str.split(" ");

        StringBuilder result = new StringBuilder();

        for (String word : words) {
            StringBuilder reversedWord = new StringBuilder(word);
            result.append(reversedWord.reverse().toString()).append(" ");
        }

        // Trim the trailing space
        String reversedWordsInPlace = result.toString().trim();

        System.out.println(reversedWordsInPlace);
	}

}
