package JavaInterviewPrograms;

import java.util.Scanner;

public class MultiplyFloatingPoints {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter float var1 value :");
		float var1 =input.nextFloat();
		
		System.out.println("Enter float var2 value : ");
		float var2 = input.nextFloat();
		
		float result = var1*var2;
		
		System.out.println("The multiplication of two numbers is : "+result);

	}

}
