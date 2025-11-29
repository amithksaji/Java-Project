package basicprogram;

public class Fruits {
	
	String fruitColour;
	int fruitPrice;
	static String fruitStall="PMJ Fruits";

	public static void main(String[] args) {
		Fruits orange=new Fruits();
		System.out.println(orange.fruitColour="Orange");
		System.out.println(orange.fruitPrice=180);
		System.out.println(Fruits.fruitStall);
		
		Fruits red=new Fruits();
		System.out.println(red.fruitColour="Red");
		System.out.println(orange.fruitPrice=150);
		System.out.println(fruitStall="Delicious Fruits");
		
		Fruits mango=new Fruits();
		System.out.println(mango.fruitColour="Yellow");
		System.out.println(mango.fruitPrice=140);
		System.out.println(Fruits.fruitStall);
		
		Fruits grapes=new Fruits();
		System.out.println(grapes.fruitColour="Black");
		System.out.println(grapes.fruitPrice=120);
		System.out.println(Fruits.fruitStall);
	}

}
