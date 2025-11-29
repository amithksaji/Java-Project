package oopspkg;

public class MethodOverLoadingPg {
	
	public void add() {
		int a=10;
		int b=20;
		int c=a+b;
		System.out.println(c);
	}	
	public void add(int a,int b) {
		int c=a+b;
		System.out.println(c);
	}
	public void add(double a,int b) {
		double c=a+b;
		System.out.println(c);
	}
	public void add(int a,double b) {
		double c=a+b;
		System.out.println(c);
	}
	public void add(int a,int b,double c) {
		double d=a+b+c;
		System.out.println(d);
	}
	public static void main(String[] args) {
	MethodOverLoadingPg ob=new MethodOverLoadingPg();
	ob.add();
	ob.add(20, 40);
	ob.add(4.5, 80);
	ob.add(10, 4.8);
	ob.add(20, 10, 6.5);
	}
}
