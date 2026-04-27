package JavaInterviewPrograms;

import java.util.Scanner;

public class ScannerClass {

	public static void main(String[] args) {
		System.out.println("Enter name to be printed: ");
		Scanner input = new Scanner(System.in);
		String name = input.next();
		System.out.println("you have entered : " +name);
		System.out.println("Enter age : ");
		
		int age = input.nextInt();
		System.out.println("You have entered : "+age);
	}

}
