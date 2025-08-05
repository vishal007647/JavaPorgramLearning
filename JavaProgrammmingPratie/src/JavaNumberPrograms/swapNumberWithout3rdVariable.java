package JavaNumberPrograms;

public class swapNumberWithout3rdVariable {

	public static void main(String[] args) {

		int a=50, b=20;
		
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("a: "+a);
		System.out.println("b : "+b);
		
		//with using third temp variable
		/*int a = 50, b = 20;

		int temp = a;
		a = b;
		b = temp;

		System.out.println("a: " + a);
		System.out.println("b: " + b);
		*/
	}

}
