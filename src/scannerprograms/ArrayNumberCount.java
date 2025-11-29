package scannerprograms;

import java.util.Scanner;

public class ArrayNumberCount {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the size of array : ");
		int arraysize=sc.nextInt();
		int[] num=new int[arraysize];
		int positiveCount = 0, negativeCount = 0, zeroCount=0;
		 
		System.out.println("Enter the numbers : ");
		for(int i=0;i<arraysize;i++)
		{
			num[i]=sc.nextInt();
		}
		  for (int i=0;i<arraysize;i++) {
	            if (num[i]>0)
	            {
	                positiveCount++;
	            }
	            else if(num[i]<0) {
	                negativeCount++;
	            }
	            else
	            {
	            	zeroCount++;
	            }
	            	
	        }

	        System.out.println("Positive numbers count: " + positiveCount);
	        System.out.println("Negative numbers count: " + negativeCount);
	        System.out.println("Zero numbers count: " + zeroCount);
	}
}
