package JavaPractice;

import java.util.Scanner;

public class BiggestNumber {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
			
		System.out.println("Enter the value for A: ");
		int A = sc.nextInt();
		
		System.out.println("Enter the value for B: ");
		int B = sc.nextInt();
		
		System.out.println("Enter the value for C: ");
		int C = sc.nextInt();
		
		System.out.println("Enter the value for D: ");
		int D = sc.nextInt();
		
		
		/*if(a>b && a>c)
		{
			System.out.println("A is the bigger number");
		}
		else if(b>a && b>c)
		{
			System.out.println("B is bigger number");
		}
		else
		{
			System.out.println("C is bigger number");
		}*/
		
		//Using terinary operators
		
		int largest1 = A>(B>C?B:C)?A:(B>C?B:C);
		int largest2 = D>largest1?D:largest1;
		
		System.out.println(largest2+ " is the biggest number");

	}

}
