package scannerprograms;

import java.util.Scanner;

public class AverageOfNumbers {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		int num, sum=0,average;
		System.out.println("Enter 10 integers : ");
		for(int i=1;i<=10;i++)
		{
			num=sc.nextInt();
			sum=sum+num;
		}
		average=sum/10;
		System.out.println("Average = "+average);
	}

}
