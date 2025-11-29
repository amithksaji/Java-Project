package basicprogram;

public class SwapNumbers {

	public static void main(String[] args) {
		int a=20,b=30;
		System.out.println("Value of a before swapping "+a+"\nValue of b before swapping "+b);
		int temp;
		
		temp=a;//20
		a=b;//30
		b=temp;//20
		
		System.out.println("\nValue of a after swapping "+a+"\nValue of b after swapping "+b);
		
		int c=10,d=20;
		System.out.println("Before Swap: c = "+c+", d = " +d);
		c = c + d;  
        d = c - d;  
        c = c - d;

        System.out.println("After Swap: c = " +c+ " d = " +d);
        
	}

}
