package JavaStarPrograms;

public class fullPyramidStarPattern {

	public static void main(String[] args) {
		
		for(int i=1;i<=4;i++)
		{
			for(int j=4;j>=i;j--)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=i;k++)
			{
				System.out.print("*");
			}
			for(int l=2;l<=i;l++)
			{
				System.out.print("*");
			}
			
			System.out.println();
		}
		// print above logic in One forloop using string
		//Merge the two star sections: Each row has (2 * i - 1) stars.
		/*  *
		   ***
		  *****
		 ******* */

	/*int totalRows = 4;
        for (int i = 1; i <= totalRows; i++) {
            String spaces = " ".repeat(totalRows - i);
            String stars = "*".repeat(2 * i - 1);
            System.out.println(spaces + stars);
        }
        */
		
		//Using i*2
		
	/*	for(int i=1;i<=4;i++)
		{
			for(int j=4;j>=i;j--)
			{
				System.out.print(" ");
			}
			for(int k=1;k<=(i*2);k++)
			{
				System.out.print("*");
			}
			
			System.out.println();
		}
		*/
	}

}
