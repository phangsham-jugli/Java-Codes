package Inheritance;
class Parents{
	int x;
	public void setX(int n) {
		this.x=n;
	}
	public int getX() {
		System.out.println("this i inside parent");		
		return x;
	}
	
	
}
class Child extends Parents { //when we call this parent will also run 
	int y;
	public void setY(int n) {
		this.y=n;
		
	}
	public int getY() {
		System.out.println("this is inside child");
		return y;
	}
	
}

public class ch_45_cdwithrry {
	public static void main(String[]args) {
		Child c=new Child();
		c.setX(50); //here i use parent class method but in if i initialize parent mehtod i cannot use child class
		c.setY(30); //parent class is called super class

		System.out.println(c.getX());
		System.out.println(c.getY());
		
	}

}
