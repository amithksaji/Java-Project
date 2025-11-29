package stringpckg;

public class BankMethods {
	double bal=56780.00;

	public static void main(String[] args) {
				BankMethods ob=new BankMethods();
				ob.display();
				System.out.println("Balance: " + ob.bal);
			    System.out.println();

				ob.deposit(34000);
				System.out.println();
				
				ob.withdraw(50000);
			
				
			}
			public void display()
			{
				String bnk_name="State Bank Of India";
				String acnt_hold_name="Rohan";
				int ac_num=1100654320;
				String branch="Kottayam";
				System.out.println("Bank Name: "+bnk_name);
				System.out.println("Account Holder Name: "+acnt_hold_name);
				System.out.println("Account Number: "+ac_num);
				System.out.println("Branch: "+branch);

			}
			
			public void deposit(double amount)
			{
				bal=bal+amount;
				System.out.println("Deposit amount is : "+amount);
				System.out.println("Final balance : "+bal);
			}
			
			public void withdraw(double withdrawamt) 
			{
			bal=bal-withdrawamt;
			System.out.println("Withdraw amount: "+withdrawamt);
			System.out.println("Final Balance: "+bal);
			}
}
