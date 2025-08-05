package JavaStarPrograms;

import javax.print.attribute.SetOfIntegerSyntax;

public class righttraingleDiamond {

	public static void main(String[] args) {
		
		for (int i=1; i<=4;i++)
		{
			for (int j=1; j<=i;j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		//Advance for loop using Array
		/*int[] rows = {1, 2, 3, 4}; // The number of stars in each row

        for (int count : rows) {
            for (int i = 0; i < count; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
        */
	}

}
