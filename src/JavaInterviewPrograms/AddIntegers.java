package JavaInterviewPrograms;

import java.util.Scanner;

public class AddIntegers {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter variable 1 value : ");
		int var1 = input.nextInt();
		System.out.println("Enter variable 2 value : ");
		int var2 = input.nextInt();
		
		int sum = var1+var2;
		System.out.println("The sum of two variables entered is : " +sum);
		

	}

}
