package JavaPractice;

public class EVENOddDigitsInNumber {

	public static void main(String[] args) {
		int num = 2465374;
		int even = 0;
		int odd = 0;
		
	while(num>0)
	{
		int remainder = num%10;
		
		if(remainder%2==0)
		{
			even=even+1;
		}
		else
		{
			odd=odd+1;
		}
		num=num/10;
	}
	System.out.println("Total even numbers in a given number are " +even);
	System.out.println("Total odd numbers in a given number are " +odd);

	}

}
