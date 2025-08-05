package selfNameStringProgramm;

public class vowelsAndConsonantInstring {

	public static void main(String[] args) {
		
		String name ="Vishal Mhaisane";
		
		String newName=name.toLowerCase();
		int vowels=0;
		int consonant=0;
		
		for(char ch:newName.toCharArray()) {
			if(ch>='a'&& ch<='z') {
				if("aeiou".indexOf(ch)!=-1) {
					vowels++;
					
				}
				else {
					consonant++;
				}
			}
		}
		System.out.println(vowels);
		System.out.println(consonant);
	}

}
