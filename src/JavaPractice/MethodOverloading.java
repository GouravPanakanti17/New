package JavaPractice;

class Calculator {
	public int add (int n1, int n2)
	{	
		int result = n1+n2;
		System.out.println(result);
		return result;
	}
	public int add (int n1, int n2, int n3)
	{
		int result = n1+n2+n3;
		System.out.println(result);
		return result;
	}
	public double add(double n1, double n2)
	{
		double result = n1+n2;
		System.out.println(result);
		return result;
		
	}
}
public class MethodOverloading {

	public static void main(String[] args) {
		
		Calculator cal = new Calculator();
		cal.add(2,3,5);

	}

}
