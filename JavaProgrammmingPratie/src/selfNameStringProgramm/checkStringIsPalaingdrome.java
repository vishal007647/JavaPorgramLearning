package selfNameStringProgramm;

public class checkStringIsPalaingdrome {

	public static void main(String[] args) {
		String name = "MADAM";
		
		String cleaned = name.replaceAll("\\s+", " ").toLowerCase();
		
		//System.out.println(cleaned);
		
		String reversed = new StringBuilder(cleaned).reverse().toString();
		
		if(reversed.equals(cleaned)) {
			System.out.println("is pallendrome");
		}
		else {
			System.out.println("Is not pallindrome");
		}
		
		
	}

}
