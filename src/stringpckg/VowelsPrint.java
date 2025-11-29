package stringpckg;

import java.util.Scanner;

public class VowelsPrint {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string : ");
		String vowels=sc.nextLine();
		char [] c=vowels.toCharArray();
		int vowelcount=0;
		
		for(char temp:c)
		{
			if(temp=='a'|| temp=='e'|| temp=='i'|| temp=='o'|| temp=='u')
			{
				vowelcount++;
			}
		}
		System.out.println("Vowel Count = "+vowelcount);
	}

}
