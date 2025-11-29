package oopspkg;

import java.util.Scanner;

interface Bank{
	public void accountDetails();
	public void balance();
	public void withdraw();
	public void deposit();
}
class FbI implements Bank{
	int balance=100000;
	static String bankName="Federal Bank Of India";
	int withdraw;
	int accountNo;
	int deposit;
	Scanner sc=new Scanner(System.in);
	
	@Override
	public void accountDetails() {
		System.out.println("WELCOME TO FEDRAL BANK OF INDIA");
		System.out.println("Enter your account number: ");
		accountNo=sc.nextInt();
		System.out.println("Your Account Details: "+accountNo+"\n"+bankName);
		
	}
	@Override
	public void balance() {
		System.out.println("Your current balance: "+balance);
		
	}
	@Override
	public void withdraw() {
		System.out.println("Enter amount for withdraw: "+withdraw);
		withdraw=sc.nextInt();
		balance=balance-withdraw;
		System.out.println("Your final balance: "+balance);
	}
	@Override
	public void deposit() {
		System.out.println("Enter amount to deposit: ");
		deposit=sc.nextInt();
		balance=balance+deposit;
		System.out.println("Your final balance : "+balance);
	}
	
}

public class BankInterface {

	public static void main(String[] args) {
		FbI ob=new FbI();
		ob.accountDetails();
		ob.balance();
		ob.withdraw();
		ob.deposit();
	}

}
