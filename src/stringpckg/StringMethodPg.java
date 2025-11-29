package stringpckg;

public class StringMethodPg {

	public static void main(String[] args) {
		
		String s="Hello World";
		String s1="hello";
		String s2="world"; //HELLO (for equalsignorecase)
		
		//equals
		System.out.println(s.equals(s1));
		System.out.println(s1.equals(s2));
		System.out.println(s1.equalsIgnoreCase(s2));
		
		//concat
		System.out.println(s1.concat(s2));
		System.out.println(3+2+s1+5+9);
		
		//contains
		System.out.println(s.contains("Abc"));
		
		//startsWith & endsWith
		System.out.println(s.startsWith("Hello"));
		System.out.println(s.endsWith("World"));
		
		//toUppercase & toLowercase
		System.out.println(s.toUpperCase());
		System.out.println(s.toLowerCase());
		
		//CharAt
		System.out.println(s1.charAt(1));
		
		//trim
		String s3="           Hello";
		//System.out.println(s3);
		System.out.println(s3.trim());
		
		//length
		System.out.println(s3.length());
		
		//replace
		System.out.println(s.replace("Hello", "Hi"));
		
		//toCharArray
		String s4="Hello July";
		char[] c=s4.toCharArray();
		for(char v:c)
		{
			System.out.println(v);
		}
		
		//split
		String st="New String Methods";
		String [] stArray=st.split(" ");
		for(String tmp:stArray)
		{
			System.out.println(tmp);
		}
		
		
	}

}
