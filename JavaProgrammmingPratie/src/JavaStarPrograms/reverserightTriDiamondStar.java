package JavaStarPrograms;

public class reverserightTriDiamondStar {

	public static void main(String[] args) {

		for (int i=1; i<=4;i++)
		{
			for (int j=4; j>=i;j--)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		
		//enhance forloop for reverse diamond pattern
		
		/*int[] starCounts = {4, 3, 2, 1};
        for (int count : starCounts) {
            for (int i = 0; i < count; i++) {
                System.out.print("*");
            }
            System.out.println();
//        }*/
	}
}


