package JavaNumberPrograms;

import java.util.Scanner;

public class leapYear {

	public static void main(String[] args) {
		 
		Scanner sc=new Scanner(System.in);
		
		int year= sc.nextInt();
		
		boolean leapYear=(year %4==0 && year%100!=0)||(year %400==0);
		if(leapYear)
		{
			System.out.println(year+ " Is a Leap Year");
		}
		
		else
		{
			System.out.println(year+ " NOT a Leap Year");
		}
	}

}
