package controlstructures;

import java.util.Scanner;

public class MultiplicationTableFor {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the number : ");
		int n=sc.nextInt();
		int i;
		System.out.println("Multiplication Table of "+n);
				for(i=1;i<=10;i++)
				{
					System.out.println(i+"*"+n+"="+(i*n));
				}
	}

}
