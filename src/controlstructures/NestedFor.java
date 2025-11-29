package controlstructures;

public class NestedFor {

	public static void main(String[] args) {
		
		for(int i =1;i<=3;i++)//outer loop
		{
			for(int j=1;j<=4;j++)//inner loop
			{
				System.out.print("*");
			}
			System.out.println();
		}

	}

}
