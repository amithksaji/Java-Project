package scannerprograms;

import java.util.Scanner;

public class MultiDimensionalPg {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value : ");
		int a=sc.nextInt();
		int b=sc.nextInt();
		int i,j;
		int[][] arr=new int[a][b];
		System.out.println("Enter the numbers: ");
		
		for(i=0;i<a;i++) {
		for(j=0;j<b;j++)
		{
			arr[i][j]=sc.nextInt();
		}
		}
		System.out.println("Entered numers are: ");
		for(i=0;i<a;i++) {
			for(j=0;j<b;j++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}
		
	}

}
