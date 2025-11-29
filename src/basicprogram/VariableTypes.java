package basicprogram;

public class VariableTypes {
	
	int stId; //Instance variable
	static String companyName="Luminar";//Static Variable
	//String stname; //instance variable

	public static void main(String[] args) {
		VariableTypes student1=new VariableTypes();
		System.out.println(student1.stId=100);
		student1.markDetails();
		
		VariableTypes student2=new VariableTypes();
		System.out.println(student2.stId=101);
		
		System.out.println(VariableTypes.companyName);
	}
	public void markDetails()
	{
		int mark=100;//Local variable
		//String subject;//Local variable
		System.out.println("Mark= "+mark);
	}
}
