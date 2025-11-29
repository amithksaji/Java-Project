package controlstructures;

public class CalculatorSwitch {

	public static void main(String[] args) {
		int a=10,b=20,choice=3;
		System.out.println("Simple Calcualtor");
		switch(choice)
		{
		case 1: 
		System.out.println("Addition value= "+(a+b));
		break;
		case 2: 
		System.out.println("Subtraction value= "+(a-b));
		break;
		case 3:
		System.out.println("Multiplication value= "+(a*b));
		break;
		case 4: 
		System.out.println("Division value= "+(a/b));
		break;
		case 5:
		System.out.println("Modulus value= "+(a%b));
		break;
		default :System.out.println("Invalid");
		}	
		System.out.println("-------------------------");
		char c='+';
		switch(c)
		{
		case '+': 
		System.out.println("a+b = "+(a+b));
		break;
		case '-': 
		System.out.println("a-b = "+(a-b));
		break;
		case '*': 
		System.out.println("a*b = "+(a*b));
		break;
		case '/': 
		System.out.println("a/b = "+(a/b));
		break;
		default :System.out.println("Invalid");
		}
	}

}
