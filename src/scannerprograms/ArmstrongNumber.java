package scannerprograms;

import java.util.Scanner;

public class ArmstrongNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		int num=sc.nextInt();
		int orginal=num;
		int rem, sum=0;
		
		while(num>0) //153  15  1  0
		{
			rem = num % 10; //3 5 1
			sum = sum +(rem * rem * rem); // 0+3*3*3=27
			num = num / 10; //15 1 0
		}
		if(sum==orginal)
		{
			System.out.println(orginal+" is Armstrong");
		}
		else
		{
			System.out.println(orginal+" is Not Armstrong");
		}
	}

}
