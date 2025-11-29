package basicprogram;

public class FirstProgram {

	public static void main(String[] args) {
		System.out.println("Amith");
		System.out.println("BCA");
		FirstProgram ob=new FirstProgram();
		ob.add();
		ob.sub();
		ob.multi();
		ob.div();
		ob.mod();
	}
	public void add() {
		int a=10,b=20;
		int c;
		c=a+b;
		System.out.println(c);
	}
	public void sub() {
		int a=50,b=10;
		int c;
		c=a-b;
		System.out.println(c);
	}
	public void multi() {
		int a=50,b=10;
		int c;
		c=a*b;
		System.out.println(c);
	}
	public void div() {
		int a=50,b=10;
		int c;
		c=a/b;
		System.out.println(c);
	}
	public void mod() {
		int a=50,b=20;
		int c;
		c=a%b;
		System.out.println(c);
	}
}
