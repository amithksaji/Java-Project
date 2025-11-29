package oopspkg;

class Persons {
    // private - accessible only within this class
    private String name = "John";

    // default (no modifier) - accessible within the same package
    int age = 25;

    // protected - accessible in the same package and by subclasses
    protected String address = "Kottayam";

    // public - accessible from anywhere
    public String job = "Software Tester";

    
    // private method
    private void displayPrivate() {
        System.out.println("Private method: Name = " + name);
    }

    // public method (can access private method inside the class)
    public void displayAll() {
        System.out.println("Age = " + age);
        System.out.println("Address = " + address);
        System.out.println("Job = " + job);
        displayPrivate(); // allowed inside the same class
    }
}

public class AccessModifierss {
    public static void main(String[] args) {
        Persons ob = new Persons();
        
//        ob.name = "John";   ❌ Not allowed (private)
//        System.out.println("Name : "+ob.name);
        System.out.println("Age = " + ob.age);          // ✅ default
        System.out.println("Address = " + ob.address);  // ✅ protected
        System.out.println("Job = " + ob.job);          // ✅ public
        System.out.println();  //for space
        
        // Accessing public method
        ob.displayAll();
    }
}
