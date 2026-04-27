package JavaPractice;

public class Arrays {

	public static void main(String[] args) {
		int[] arr1 = new int[5];
		arr1[0] = 10;
		arr1[1] = 15;
		arr1[2] = 16;
		arr1[3] = 52;
		arr1[4] = 54;
		
		int[] arr2 = {1,2,5,6,8};
		
		for(int i=0; i<arr1.length; i++)
		{
			System.out.println(arr1[i]);
		}
		
		System.out.println("--------------------------------------------");
		
		for(int j=0; j<arr2.length;j++)
		{
			System.out.println(arr2[j]);
		}
		
		String[] name ={ "Gourav","Panakanti","Deepthi","Darbha"};
		for(int i =0; i<name.length;i++)
		{
			System.out.println(name[i]);
		}

	}

}
