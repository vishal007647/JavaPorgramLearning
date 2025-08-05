package JavaNumberPrograms;

public class largestofThreeNumber {

	public static void main(String[] args) {
		
		int a=500,b=5000,c=1170;
		
		if(a>b && a>c)
		{
			System.out.println("A is greater than B & C");
		}
		else if(b>c && b>a) 
		{
			System.out.println("B is greater than A & C");
		}
		else
		{
			System.out.println("C is greater than B & A");
		}
	}

}
