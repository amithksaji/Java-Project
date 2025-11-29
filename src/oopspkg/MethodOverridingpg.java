package oopspkg;

class Phone1{
	
	public void call() {
		System.out.println("Calling");
	}
}
class SamsungM extends Phone1 {
	
	@Override
	public void call() {
	System.out.println("Samsung call");
		super.call();
	}
}

public class MethodOverridingpg {

	public static void main(String[] args) {
		SamsungM ob=new SamsungM();
		ob.call();
	}
}
