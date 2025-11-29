package oopspkg;

interface BasicAnimal{
	public void eat();
	public void sleep();
}
class Monkey{
	public void Jump() {
		System.out.println("Monkey is Jumping");
	}
	public void Bite() {
		System.out.println("Monkey can bite");
		}
	}

class Human extends Monkey implements BasicAnimal{
	public void speak() {
		System.out.println("Human can speak");
	}

	@Override
	public void eat() {
		System.out.println("Human is eating");
		
	}

	@Override
	public void sleep() {
		System.out.println("Human is sleeping");
		
	}
	
}

public class AnimalInheritance {

	public static void main(String[] args) {
		Human ob=new Human();
		ob.speak();
		ob.Jump();
		ob.Bite();
		ob.eat();
		ob.sleep();
	}

}
