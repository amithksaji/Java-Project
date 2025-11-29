package scannerprograms;

import java.util.Scanner;

public class ReverseNumber {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number : ");
		int n=sc.nextInt();       //546 645
		int rev=0;
		
		while(n>0)              //546 54 5 0
		{
			int rem=n%10;      //546%10=6  54%10=4  5%10=5
			rev=rev*10+rem;   //0*10+6=6  6*10+4=64  64*10+5=645
			n=n/10;           //546/10=54 54/10=5 5/10=0
		}
		System.out.println("Reverse number is : "+rev);
	}
}
