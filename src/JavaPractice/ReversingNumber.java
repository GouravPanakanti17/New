package JavaPractice;

public class ReversingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 12345;
		//int rev = 0;
		System.out.println("Actual number is " + num);
		
		/*while(num!=0)
		{
			rev = rev*10+num%10;
			num=num/10;
		}*/
		
		StringBuffer sb = new StringBuffer(String.valueOf(num));
		StringBuffer rev = sb.reverse();
		System.out.println("reversed number is " +rev);
	}

}
