package StringProgramms;

public class removeSpaceFromString {

	public static void main(String[] args) {
		
		String space=" j a v a vishal mhaisane ";
		
		String replaceSpace=space.replaceAll("\\s", "");
		
		System.out.print("Spaced Removed String: " + replaceSpace);
	}

}
