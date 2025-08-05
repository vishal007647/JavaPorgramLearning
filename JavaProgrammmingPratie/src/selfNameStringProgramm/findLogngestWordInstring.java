package selfNameStringProgramm;

public class findLogngestWordInstring {

	public static void main(String[] args) {
		String name="Vishal Mhaisane SADFGHJKHGG";
		
		String []a1=name.split(" ");
		String longest=" ";
		
		for(String w:a1) {
			if(w.length()>longest.length()) {
				longest=w;
			}
		}
		System.out.println(longest);
	}

}
