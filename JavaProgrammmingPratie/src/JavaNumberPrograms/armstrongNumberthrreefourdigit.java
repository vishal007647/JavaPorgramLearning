package JavaNumberPrograms;

import java.util.Scanner;

public class armstrongNumberthrreefourdigit {

	public static void main(String[] args) {
		 //Armstrong number that equals sum its own digits
		
		//Scanner sc= new Scanner(System.in);
		//System.out.println("Enter a Number: ");
		int number=153;
		int t1= number;
		int leng=0;
	
		while(t1!=0)
		{
			leng=leng+1;
			t1=t1/10;
			
		}
		int t2=number;
		int arm=0;
		int rem=1;
		
		while(t2!=0)
		{
			int mul=1;
			rem=t2%10;
			for(int i=1;i<=leng;i++)
			{
				mul=mul*rem;
			}
			arm=arm+mul;
			t2=t2/10;
			
		}
		if(arm==number)
		{
			System.out.println(number+"is armstrong number");
		}
		else
		{
			System.out.println(number+"is NOT armstrong number");
		}
		

	}

}
