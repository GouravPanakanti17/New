package JavaInterviewPrograms;

import java.util.Scanner;

public class SwapTwoNumbers {

	public static void main(String[] args) {
		
		/*
		 * Scanner sc = new Scanner(System.in);
		 * System.out.println("ENter the value of a = "); int a = sc.nextInt();
		 * System.out.println("ENter the value of b = "); int b = sc.nextInt();
		 * System.out.println("Before swapping a = " +a);
		 * System.out.println("Before swapping b = " +b);
		 * 
		 * int temp; temp = a; a=b; b=temp; System.out.println("After swapping a = "
		 * +a); System.out.println("After swapping b = " +b);
		 */
		
		//Code for swapping numbers without temperory variable
		
		int a = 13;
		int b = 25;
		System.out.println("Before swapping ");
		System.out.println("a= " +a);
		System.out.println("b= " +b);
		a= a-b;//-10
		b=a+b; //10
		a=b-a;//20
		
		System.out.println("After swapping ");
		System.out.println("a= " +a);
		System.out.println("b= " +b);
	}

}
