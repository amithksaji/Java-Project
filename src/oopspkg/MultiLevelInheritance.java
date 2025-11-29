package oopspkg;

class Animal{
	public void animalMethod() {
		System.out.println("Animal Properties");
	}
}

class Lion extends Animal{
	public void lionMethod() {
		System.out.println("Lion Details");
	}
}

class Cub extends Lion{
	public void cubMethod() {
		System.out.println("Cub Details");
	}
}

public class MultiLevelInheritance {

	public static void main(String[] args) {
		Cub ob=new Cub();
		ob.cubMethod();
		ob.lionMethod();
		ob.animalMethod();
	}
}
