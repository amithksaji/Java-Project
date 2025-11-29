package oopspkg;

	class Shapes{
		public void area(){
			System.out.println("Area of different shapes : ");
		}
	}
	class Recatangle extends Shapes{

		@Override
		public void area() {
			
			super.area();
			int l=20,b=10;
			int area=l*b;
			System.out.println("Area of rectangle= "+area);
		}
		
	}
	class circle extends Shapes{

		@Override
		public void area() {
			
			super.area();
			int r=5;
			double area=3.14*r*r;
			System.out.println("Area of cicle: "+area);
		}
		
	}
	public class ShapesPg {

	public static void main(String[] args) {
		Recatangle ob=new Recatangle();
		ob.area();
		circle ob2=new circle();
		ob2.area();
	}
}
