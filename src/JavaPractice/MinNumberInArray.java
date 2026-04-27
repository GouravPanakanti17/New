package JavaPractice;

public class MinNumberInArray {

	public static void main(String[] args) {
		int a[][] = {{9,2,3}, {7,8,5},{5,4,15}};
		int min = a[0][0];
		
		for(int i=0; i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(a[i][j]<min)
				{
					min=a[i][j];
				}
			}
		}
		System.out.println("Minimum no in the given matrix is " +min);
		

	}

}
