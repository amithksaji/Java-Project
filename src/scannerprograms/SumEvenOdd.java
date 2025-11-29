package scannerprograms;

import java.util.Scanner;

public class SumEvenOdd {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("How many integers : ");
		int n=sc.nextInt();
		int num, evensum=0, oddsum=0;
		
		for(int i=0;i<n;i++)
		{
			num=sc.nextInt();
		if(num%2==0) {
			evensum+=num;
		}
		else {
		oddsum+=num;
		}	
		}
		System.out.println("Sum of even numbers = " + evensum);
		System.out.println("Sum of odd numbers = " + oddsum);
	}

}
