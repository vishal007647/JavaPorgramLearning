package JavaNumberPrograms;

public class palandromenumber {

	public static void main(String[] args) {
		//number that remains the same when it is reversed
		
		int num=16461;
		int temp=num; //preserve the original number
		int rev=0;
		
		while(temp!=0)
		{
			rev=rev*10 + temp%10;
			temp=temp/10;
		}
		if (rev==num)
		{
			System.out.println(num+" Palindrome Number");
			
		}
		else 
		{
			System.out.println(num+" Not Pallindrome Number");
		}

				
	}
	

}
