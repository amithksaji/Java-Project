package oopspkg;

abstract class Car{
	
	public void  speedEngine() {
		System.out.println("Speed of Engine= 250 km/h ");
	}
	abstract public void acceleration();
	abstract public void mileage();
}
class Defender extends Car{

	@Override
	public void acceleration() {
		System.out.println("Defender Acceleration");
	}

	@Override
	public void mileage() {
		System.out.println("Defender Mileage");
	}
}
class Fortuner extends Car{

	@Override
	public void acceleration() {
		System.out.println("Fortuner Acceleration");
		
	}

	@Override
	public void mileage() {
		System.out.println("Fortuner Mileage");
	}
}

public class AbstractionPg {

	public static void main(String[] args) {
		Car ob=new Defender();
		ob.acceleration();
		ob.mileage();
		ob.speedEngine();
	
		Car ob1=new Fortuner();
		ob1.acceleration();
		ob1.mileage();
		ob1.speedEngine();
	}
}
