package JavaPractice;

public class PalindromeNumber {

	public static void main(String[] args) {
		int num = 123;
		int temp = num;
		int rev = 0;
	
		System.out.println("Number before reversing is " +num);
		
		while(num!=0)
		{
			rev = rev*10+num%10;
			num=num/10;
		}
	System.out.println("Number after reversing is " +rev);
	
	if(temp==rev)
	{
		System.out.println("Number is palindrome number");
	}
	else
	{
		System.out.println("Number is not a palindrome");
	}

	}

}
