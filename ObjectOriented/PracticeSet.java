package ObjectOriented;


class Employee{
int salary;
String name;

public void setName(String n){
	name=n;
}
public String getName(){
	return name;
}

public void setSalary(int n){ //this is for salary
	salary=n;
}

public int getSalary() {
	return salary;
}


}

public class PracticeSet {
	public static void main(String[]args) {
		Employee phangs=new Employee();
		//we can set our name in this way also phangs.name=phangsham; and later
		phangs.setName("Phangsham");//setName;
		System.out.println("My name is:"+phangs.getName());//printing name;
		
		
		//we can set salary like this also-> phangs.salary=400;
		phangs.setSalary(5000);//setting salary
		System.out.println("salary:"+phangs.getSalary());//getting salary
		
	}

}



