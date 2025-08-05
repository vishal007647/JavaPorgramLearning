package arrayProgramms;

public class largestinArray {

	public static void main(String[] args) {
		
		int[] numbers= {10,30,50,40,80};
		
		int largest =numbers[0]; //assume first element is largest
		
		for(int i=1;i<numbers.length;i++)
		{
			if(numbers[i]> largest)
			{
				largest = numbers[i];
			}
		}
		System.out.println("The Largest number is: " + largest);
		
		int[] numbers= {10,30,50,40,80};
		
		int largest=number[0];
		for( int i=1;i<number.length;i++)
		{
			if(number[i]>largest)
			{
				largest =number[i];
			}
		}
	}

}
