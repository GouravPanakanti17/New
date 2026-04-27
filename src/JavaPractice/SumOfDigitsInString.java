package JavaPractice;

public class SumOfDigitsInString {

	public static void main(String[] args) {
	 String str = "abe234jrfb768cdf8";
	 
	int sum = 0;
	for(int i=0; i<str.length(); i++)
	{
		if(Character.isDigit(str.charAt(i)))
		{
			sum = sum+Character.getNumericValue(str.charAt(i));
		}
	}
	System.out.println(sum);
	
	}
	
}
	