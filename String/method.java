package String;

public class method {

	public static void main(String[] args) {
		String name= "Phangsham" ;
		System.out.println(name);
		//to check length of name
		int value= name.length();
		System.out.println(value);//use () alway for method
		//to convert into uppercase
	    String s=name.toUpperCase();
	    System.out.println(s);
	    //to convert into lower case
	    String i=name.toLowerCase();
	    System.out.println(i);
	    //to trim the gap
	    String hh="  style  ";
	    String j=hh.trim();
	    System.out.println(j);
	    //it will write the name from index 3
	    String r=name.substring(2);
	    System.out.println(r);
	    //it can have start and end index nuber but end is excluded
	    String o=name.substring(0,5);
	    System.out.println(o);
	    // to replace p with m
	    String h=name.replace('p','m');
	    System.out.println(h);
	    //to check name start with or end with like boolean
	    System.out.println(name.startsWith("Ph"));
	    System.out.println(name.endsWith(i));
	    //to check what char at index 4
	    System.out.println(name.charAt(4));
	    //to check index
	    System.out.println(name.indexOf('m'));
	    
	    

	}

}
