//ENCAPSULATION
package AccessModifier;
class employee{
	private int id;  //private is called access specifier
	private String name;
	
	public void setId(int n) { //<--is called setter
		this.id=n;             //without this program can also be run 
	}
	
	public int getId() {  //this is called getter
		return id;
	}
	
	public void setName(String n) { //this is also can be add
		this.name=n;
	}                                //FOR SET ALWAYS USE VOID BECAUSE IT DOESN'T RETURN ANY VALUE
	
	public String getName() {
		return name;
	}
	
}

public class Private {
public static void main(String[]args) {
	employee p=new employee();
	//p.id=55;
	//p.name="phangs";-->this will show error due to private class this can olny save using getter and setter
	
	p.setId(56);
	p.setName("phangsham");
	System.out.println("hello "+p.getName()+" this is your id no:"+p.getId());
	
}
}
