package ObjectOriented;
class employee {
 int id;
 String name;
 int salary;
 public void details() {
	 System.out.println("id is :"+id);
	 System.out.println("name is:"+name);
 }
 public int getsalary() {
	 
	 return salary;
 }
 
}

public class Custom_Class {
public static void main(String[]args) {
	employee harry=new employee();//initializing
	employee phangs=new employee();
	
	//setting attributes for phangs
	 phangs.id=56;
	 phangs.salary=55000;
	 phangs.name="Phangs";
	 
	 //setting attributes for herry
	harry.id=12;
	harry.salary=12000;
	harry.name="harry";
	
	//printing atttributes
	//System.out.println(harry.name);
	//System.out.println(harry.id);
	phangs.details();
	System.out.println("salary:" +phangs.getsalary());
	System.out.println("\n");
	harry.details();
	System.out.println("salary:"+harry.getsalary());
}
	
}
