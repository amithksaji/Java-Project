package controlstructures;

public class NestedIf {

	public static void main(String[] args) {
		int age=18,weight=60;
		if(age>=18) {
			if(weight>50) {
				System.out.println("Eligible for blood donation");
			}
			else {
				System.out.println("Under weight; Not eligible");
			}
		}
		else {
			System.out.println("Not Eligible for blood donation");
		}

	}

}
