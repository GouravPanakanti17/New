package JavaPractice;

public class StringReverseUsingArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "abcd";
		String rev = "";
		
		char a[] = str.toCharArray();
		int length = a.length;
		
		for(int i= length-1; i>=0; i--)
		{
			rev = rev+ a[i];
		}
		System.out.println(rev);
	}

}
