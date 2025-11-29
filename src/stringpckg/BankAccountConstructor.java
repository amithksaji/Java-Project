package stringpckg;

public class BankAccountConstructor {
	int accNumber;  //instance variable
	String accHolderName;   //instance variable
	double bal;    //instance variable
	
	public BankAccountConstructor(int accNumber, String accHolderName, double bal)   //parameters
	{
		this.accNumber=accNumber;
		this.accHolderName=accHolderName;
		this.bal=bal;
	}
	
	public void display()
	{
	System.out.println("Account Number : " +accNumber);
	System.out.println("Account Holder : " +accHolderName);
	System.out.println("Balance : "+bal);
	System.out.println();
	}

	public static void main(String[] args) {
		BankAccountConstructor ob=new BankAccountConstructor(11020581,"Manu",56890);
		ob.display();
		
		BankAccountConstructor ob1=new BankAccountConstructor(11020582,"Sam",60000);
		ob1.display();
	
		BankAccountConstructor ob2=new BankAccountConstructor(11020583,"Rahul",95000);
		ob2.display();
		BankAccountConstructor ob3=new BankAccountConstructor(11020584,"Alan",80000);
		ob3.display();
	}

}
