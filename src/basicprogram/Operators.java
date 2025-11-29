package basicprogram;

public class Operators {

	public static void main(String[] args) {
		
		System.out.println("----Arithmetic Operators----");
		int a=20,b=10;
		System.out.println("a+b ="+(a+b));
		System.out.println("a-b ="+(a-b));
		System.out.println("a*b ="+(a*b));
		System.out.println("a/b ="+(a/b)); //Quotient
		System.out.println("a%b ="+(a%b)); //Remainder
		
		System.out.println("----Assignment Operators----");
		int c=a;
		System.out.println("c=a "+c);
		System.out.println("a+=b "+(a+=b)); // a=a+b a=20+10=30
		System.out.println("a-=b "+(a-=b)); //a=a-b a=30-10=20
		
		System.out.println("----Relational Operators----");
		int v1=20,v2=30;
		System.out.println("v1>v2 "+(v1>v2));
		System.out.println("v1<v2 "+(v1<v2));
		System.out.println("v1==v2 "+(v1==v2));
		System.out.println("v1<=v2 "+(v1<=v2));
		System.out.println("v1>=v2 "+(v1>=v2));
		System.out.println("v1!=v2 "+(v1!=v2));
		
		System.out.println("----Logical Operators----"); //&&  ||  !
		// A B	A&&B	A!!B	!A	!B
		// T T	 T		 T		F	F
		// T F	 F		 T		F	T
		// F T	 F		 T		T	F
		// F F	 F		 F		T	T
		String un="abc";
		String pw="abc123";
		
		System.out.println((un=="abc")&&(pw=="abc123")); //True
		System.out.println((un=="abcd")&&(pw=="abc123")); //False
		System.out.println((un=="abc")||(pw=="abc1234")); //True
		System.out.println(!(un=="abc")); //False
		System.out.println(!(pw=="abc")); //True
		
		System.out.println("----Unary Operators----");
		//++  ---> increment by 1
		//--  ---> decrement by 1
		int u=27;
		System.out.println(u++);//post incremnet
		System.out.println(u);
		System.out.println(++u); //pre-increment
		
		System.out.println(u--);
		System.out.println(u);
		System.out.println(--u);
		

	}

}
