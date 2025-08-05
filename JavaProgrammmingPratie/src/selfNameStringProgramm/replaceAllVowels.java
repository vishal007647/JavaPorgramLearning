package selfNameStringProgramm;

public class replaceAllVowels {

	public static void main(String[] args) {
		
		String name = "Vishal Mhaisane";
		
		String replaced =name.replaceAll("(?i)[aeiou]", "*");
		
		System.out.println(replaced);
		
		// write a ode to replace "a" before "n" with "P"
		 String replaced1 = name.replaceAll("a(?=n)", "P");

	        System.out.println(replaced1);
		
	}

}
