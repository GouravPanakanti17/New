package JavaInterviewPrograms;

import java.util.Scanner;

public class PrintQuotientAndReminder {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Please enter var1 value : ");
		int var1 = input.nextInt();
		
		System.out.println("Please enter var2 value : ");
		int var2= input.nextInt();
		
		int Quotient = var1/var2;
		int reminder = var1%var2;
		
		System.out.println("The Quotient of two numbers entered is " +Quotient);
		System.out.println("The reminder of two numbers entered is " +reminder);

	}

}
