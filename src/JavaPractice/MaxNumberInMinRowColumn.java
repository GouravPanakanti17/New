package JavaPractice;

public class MaxNumberInMinRowColumn {

	public static void main(String[] args) {
		int a[][] = {{9,2,1}, {7,8,5},{5,4,15}};
		
		/*9 2 3
		  7 8 5
		  5 4 15
		  Here the min number is 2 and it is in 1 column. So the Max number in the column 1 should be 8. * should be the output value. */
		int min = a[0][0];
		int minCol = 0;
		
		for(int i=0; i<3;i++)
		{
			for(int j=0;j<3;j++)
			{
				if(a[i][j]<min)
				{
					min=a[i][j];
					minCol = j;
				}
			}
		}
		int max = a[0][minCol];
		//int k=0;
		
		for(int k=0;k<3;k++)
		{
			if(a[k][minCol]> max)
			{
				max=a[k][minCol];
				
			}
			//k++;
			
		}
		System.out.println("Max no in the given matrix is " +max);
		

	}

}
