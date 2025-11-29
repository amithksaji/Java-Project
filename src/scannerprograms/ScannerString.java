package scannerprograms;

import java.util.Scanner;

public class ScannerString {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter First Name : ");
		String fname=sc.next();
		System.out.println("Enter Last Name : ");
		String lname=sc.next();
		String fullname=fname+lname;
		System.out.println("Full Name : "+fullname);
		
//************************************************************		
		System.out.println("Enter a string");
		char c1=sc.next().charAt(0);
		System.out.println(c1);

	}

}
