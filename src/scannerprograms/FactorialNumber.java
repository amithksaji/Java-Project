package scannerprograms;

import java.util.Scanner;

public class FactorialNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num=sc.nextInt();
		int fact=1;
		
		for(int i=1;i<=num;i++)
		{
			fact=fact*i;
		}
		System.out.println("Factorial of "+num+ " is : "+fact);
		
//		System.out.print("Factorial of " + num + " = ");
//		for(int i=num;i>=1;i--) {
//			System.out.print(i);
//			if(i>1)
//				System.out.print("*");
//			fact=fact*i;
//		}
//		System.out.println("="+fact);
	}

}
