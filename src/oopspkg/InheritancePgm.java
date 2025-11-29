package oopspkg;

class Person{
	
		String name;
		int age;
}

class Student extends Person{
		int Student_id;
		
		public void display_students() {
			System.out.println("Name of student = "+name);
			System.out.println("Age = "+age);
			System.out.println("Student ID = "+Student_id);
	}
}

public class InheritancePgm {

	public static void main(String[] args) {
		Student ob=new Student();
		ob.name="Shibin";
		ob.age=23;
		ob.Student_id=124;
		ob.display_students();
	}
}