package arrayProgramms;

public class sumOfArray {

	public static void main(String[] args) {
		int a[]= {5,6,8,9,77};
		
		int sum=0;
		
		for(int i=0;i<a.length;i++)
		{
			sum=sum+a[i];
		}
		System.out.println("sum of array elements:"+ sum);
	}

}
