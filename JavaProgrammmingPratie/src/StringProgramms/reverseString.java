package StringProgramms;

public class reverseString {

	public static void main(String[] args) {
		
		String str="Vishal";
		
		//1st Approach
		
		/*char a[]= str.toCharArray();
		
		for(int i=a.length-1;i>=0;i--)
			
		{
			System.out.print(a[i]);
		}*/
		
		//2nd Approach

		for(int i=str.length()-1;i>=0;i--)
		{
			System.out.print(str.charAt(i));
		}
		//3rd Approach
		StringBuffer sb=new StringBuffer(str);
		System.out.println(sb.reverse());
		
		//4th Approach
		
		StringBuilder sbld=new StringBuilder(str);
		System.out.println(sb.reverse());
	}

}
