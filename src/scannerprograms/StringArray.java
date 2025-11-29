package scannerprograms;

import java.util.Scanner;

public class StringArray {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the value : ");
		int arraysize=sc.nextInt();
		String [] names=new String[arraysize];
		System.out.println("Enter the names : ");
		for(int i=0;i<arraysize;i++)
		{
			names[i]=sc.next();
		}
		System.out.println("Entered names : ");
		for(String name:names) //for-each loop
		{
		System.out.println(name);
		}
	}

}
