package JavaNumberPrograms;

public class LargestOfGtwousingTernaryOperator {

	public static void main(String[] args) {
		
		int a=30;
		int b=20;
		
		String result= (a>b)? "A is greater than B" 
				:(a<b) ?  "B is greater than A"
				: "A equals to B";
		System.out.println(result);
	}

}
