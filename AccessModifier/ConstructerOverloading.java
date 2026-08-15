package AccessModifier;
class MainEmployee{
	
    int id;
	String name;
 
	//1
	 public MainEmployee() {
	   id=58;
	   name="phangsham";
	 }                                   //-->this also constructer with already name and id
	 
	 //2
	public MainEmployee(int Id,String Name) {
	    id=Id;
	    name=Name;
	}
}

public class ConstructerOverloading { //two or more constructor at time
public static void main(String[]args) {

	MainEmployee phangs=new MainEmployee();  //inside function there is nothing no constructor will understand and run 1 method
	
	System.out.println(phangs.id);
	System.out.println(phangs.name);
	
}


}
