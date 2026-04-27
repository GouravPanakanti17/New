package JavaPractice;

public class NumberofDigitisInNumber {

	public static void main(String[] args) {

		int num = 120050;
		int count = 0;
		
		while(num!=0)
		{
			num=num/10;
			count=count+1;
		}
		System.out.println("Total no of digits in a number are " +count);
	}

}
