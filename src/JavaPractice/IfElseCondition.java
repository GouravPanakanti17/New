package JavaPractice;

public class IfElseCondition {

	public static void main(String[] args) {
	int[] arr1 = {1,2,4,5,8,10,12,15,17,19,22,26,32,34,36,41};
	
	for(int i=0; i<arr1.length;i++)
	{
		if(arr1[i]%2 == 0)
		{
			System.out.println(arr1[i]);
		}
		else
		{
			System.out.println(arr1[i] + " is not divisible by 2");
		}
	}

	}

}
