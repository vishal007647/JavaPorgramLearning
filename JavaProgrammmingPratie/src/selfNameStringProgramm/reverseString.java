package selfNameStringProgramm;

public class reverseString {

	public static void main(String[] args) {
		 String name = "Vishal Mhaisane";
		 
		 //StringBuilder sb = new StringBuilder(name);
		 
		 //System.out.println(sb.reverse());
		 
		 //Approach two only reverse name at there place
		 
		 //reverse character wise
		 String reverseChars = new StringBuilder(name).reverse().toString();
		 
		 System.out.println(reverseChars);
		 
		 //reverse Word wise covert to string array
		 String[] words=name.split(" ");
		 
		 //take one empty string
		 
		 String reverseWords= " ";
		 
		 for(int i=words.length-1;i>=0;i--) {
			 
			 reverseWords = reverseWords+words[i];
			 if(i!=0) {
				 reverseWords=reverseWords+" ";
			 } 
				 
			 }
		   
			 
		 System.out.println(reverseWords);

		 
		 
		 
	}

}
