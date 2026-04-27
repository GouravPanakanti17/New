package JavaInterviewPrograms;

import java.util.Scanner;

public class PrintASCINumber {

	public static void main(String[] args) {
		Scanner input = new Scanner(System.in);
		
		System.out.println("Enter a character : ");
		char value =input.next().charAt(0);
		
		int result = (int)value;
		System.out.println("The ASCII value of the character is :" +result);
		

	}

}
