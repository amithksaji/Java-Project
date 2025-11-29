package stringpckg;

import java.util.Scanner;

public class ReverseStringPg {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the string : ");
		String r=sc.next();
		String rev="";
		
		for(int i=r.length()-1;i>=0;i--)
		{
			rev=rev+r.charAt(i);	
		}
		System.out.println("Reversed String : "+rev);
	}

}
