package JavaPractice;

public class SumOfDigitsinNumber {

	public static void main(String[] args) {
		int num = 22688965;
		int sum = 0;
		
		while (num>0)
		{
			int remainder = num%10;
			sum=sum+remainder;
			num=num/10;
		}
		System.out.println("Sum of numbers is " +sum);
	}

}
