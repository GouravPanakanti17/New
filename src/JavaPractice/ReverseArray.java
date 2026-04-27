package JavaPractice;

public class ReverseArray {

	public static void main(String[] args) {
		int[] arr2 = {1,2,5,6,8};
		int count =0;
		
		for(int i=arr2.length-1; i>=0; i--)
		{
			System.out.println(arr2[i]);
		}
		for(int i=0; i<arr2.length;i++)
		{
			count = count+1;
			
		}
		System.out.println(count);
	}

}
