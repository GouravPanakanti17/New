  package JavaPractice;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String str = "Gourav";
		String rev = "";
		int length = str.length();
		
		for(int i= length-1; i>=0; i--)
		{
			rev = rev+ str.charAt(i);
		}
		System.out.println("reversed string is " +rev);
	}

}
