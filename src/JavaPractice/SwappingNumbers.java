package JavaPractice;

public class SwappingNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a = 5;
		int b =  10;
		
		System.out.println("Values before swapping are " +a+" "+b);
		
		/*System.out.println("Values before swapping are " +a+" "+b);
		int t = a;
		a=b;
		b=t;
		
		System.out.println("Values after swapping are " +a+" "+b);*/
		
		//Logic 2
		
		/*a=a+b; // 130
		b=a-b; // 130-10 = 120
		a=a-b; // 130-120 = 10*/
		
		//Logic 3
		
		a=a*b; //5*10 = 50
		b=a/b; // 50/10 = 5
		a=a/b; // 50/5 = 10
		
		System.out.println("Values after swapping are " +a+" "+b);

	}

}
