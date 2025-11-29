package stringpckg;

public class MethodOfShapes {

	public static void main(String[] args) {
	MethodOfShapes ob =new MethodOfShapes();
			ob.square();
			
			double rectarea=ob.rectangle(20, 10);
			System.out.println("Area of rectangle= "+rectarea);
			
			double triarea=ob.triangle();
			System.out.println("Area of triangle= "+triarea);
			
			ob.circle(7.0);

	}
	//Method without return type and without arguments
	public void square()
	{
		int side=5;
		int area=side*side;
		System.out.println("Area of square= "+area);
	}
	//Method with return type and with arguments
	public double rectangle(double l,double b)
	{
		double rect=l*b;
		return rect;
	}
    //Method with return type and without arguments
	public double triangle()
	{
		double b=2,h=4;
		double area=0.5*b*h;
		return area;
	}
	//Method without return type and with arguments
	public void circle(double r)
	{
		double area=3.14*r*r;
		System.out.println("Area of circle= "+area);
	}

}
