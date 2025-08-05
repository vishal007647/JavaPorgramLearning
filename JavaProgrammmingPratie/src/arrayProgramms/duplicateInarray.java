package arrayProgramms;

public class duplicateInarray {

	public static void main(String[] args) {
     
		int a[]= {20,10,10,20,50,30};
		
		for(int i=0;i<a.length;i++)
		{
			for(int j=i+1;j<a.length;j++)
			{
				if(a[i]==a[j]&& (i!=j))
				{
					System.out.println(a[j]);
				}
			}
		}
		
		}
		
	}


