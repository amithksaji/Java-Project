package scannerprograms;

import java.util.Scanner;

public class StringPgmOfUsernamePassword {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the values: ");
		int num=sc.nextInt();
		String [][] users=new String[num][2];
		System.out.println("Usename & Password");
		
		for(int i=0;i<num;i++)
		{
			System.out.println("Enter username for "+(i+1)+":");
			users[i][0]=sc.next();
			System.out.println("Enter password for "+(i+1)+":");
			users[i][1]=sc.next();
		}
		System.out.println("Username & Password");
		for(int i=0;i<num;i++)
		{
			 System.out.println(" Username: " + users[i][0] + ", Password: " + users[i][1]);
		}

	}

}
