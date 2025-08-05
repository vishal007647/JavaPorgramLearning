package arrayProgramms;

public class sortingOfArray {

	public static void main(String[] args) {
		int a[]= {10,30,50,40,90,100};
		
		//simple bubble sort
		for (int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				//swap element
				if (a[i]>a[j])
				{
					int temp=a[i];
					a[i]=a[j];
					a[j]=temp;
				}
			}
		}
		//Pritn sorted array
		System.out.println("Sorted array is");
		for(int num: a)
		{
			System.out.println(num);
		}
	}

}
