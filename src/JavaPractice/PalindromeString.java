package JavaPractice;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "madam";
		String original = str;
		String rev = "";
		System.out.println("Original string is " +str);
		
		for(int i=str.length()-1; i>=0;i--)
		{
			rev= rev+str.charAt(i);
		}
		System.out.println("String after reversing is " +rev);
		
		if(original.equalsIgnoreCase(rev))
		{
			System.out.println(str + " is palindrome string");
		}
		else
		{
			System.out.println(str + " is not a palindrome string");
		}

	}

}
