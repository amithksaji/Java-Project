package oopspkg;

interface Bike{
	public void bikeSpeed();
	public void bikeAcceleration();
}
interface MotorBike extends Bike{
	
}

class Splendor implements MotorBike{

	@Override
	public void bikeSpeed() {
		System.out.println("Splendor Speed");
	}

	@Override
	public void bikeAcceleration() {
		System.out.println("Splendor Acceleration");
	}
}

public class InterfacePg {

	public static void main(String[] args) {
	MotorBike ob=new Splendor();
	ob.bikeAcceleration();
	ob.bikeSpeed();
	}
}
