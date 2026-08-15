package AccessModifier;
class Employee{
    int id;
	String name;
 
	/*
    public void setId(int n) {	
		id=n;
	}
	public int getId() {
		return id;
	}
	
	public void setName(String n) {
		name=n;
	}
	public String getName() {
		return name;
	}
	*/  //---> without writing this we can write constructor
	
	//  public Employee() {
	 // id=58;
	//	name="phangsham";
	//  } -->this also constructer with already name and id
	
	public Employee(int Id,String Name) {
	    id=Id;
	    name=Name;
	}
	
	
}
public class Constructer {
	public static void main(String[]args) {
		Employee p=new Employee(56,"phangsham");  //(Id,Name)
				
	//	p.setId(56);
	//	p.setName("phangsham");
		System.out.println(p.id);
       System.out.println(p.name);
		
	}

}
