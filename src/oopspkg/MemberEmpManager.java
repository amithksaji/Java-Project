package oopspkg;

class Member{
	String name;
	int age;
	int phoneno;
	String address;
	double salary;
	
	public void printDetails() {
		System.out.println("Name : "+name);
		System.out.println("Age : "+age);
		System.out.println("Phone number : "+phoneno);
		System.out.println("Address : "+address);
		System.out.println("Salary : "+salary);
	}
}

class Employee extends Member{
	String specialization;
	public void employeeMethod() {
		System.out.println("Employee specialization : "+specialization);
	}
}

class Manager extends Member{
	String department;
	public void managerMethod() {
		System.out.println("Department : "+department);
	}
}

public class MemberEmpManager {

	public static void main(String[] args) {
		Employee emp=new Employee();
		emp.name="Shibin";
		emp.age=23;
		emp.phoneno=98765401;
		emp.address="Alapuzha";
		emp.salary=100000;
		emp.specialization="Software Tester";
		System.out.println("------------Employee Details----------");
		emp.printDetails();
		emp.employeeMethod();
		
		Manager mng=new Manager();
		mng.name="Bles";
		mng.age=22;
		mng.phoneno=80765401;
		mng.address="Aluva";
		mng.salary=95000;
		mng.department="IT Department";
		System.out.println("\n------------Manager Details------------");
		mng.printDetails();
		mng.managerMethod();
	}
}
