package Inheritance;
class base{
	int x;
	public void setX(int n) {
		x=n;
	}
	public int getX() {
		return x;
	}
	
	base(){ //constructor
		System.out.println("inside base");
		}
	
	base(int a){
		System.out.println("this overload constructer is the value of a:"+a);//overload 1
	}
}


	class base2 extends base{
	 int y;
	 
	 public void setY(int n) {
		 y=n;
	 }
	
	 public int getY() {
		 return y;
	 }
     
	 base2(){
		 //super(4);//this is the value for a now due to this base int will run
		 System.out.println("inside base2");
	 }
	 
	 base2(int a,int b){
		  super(a);// this will run first a
		 System.out.println("this is constructer overload b:"+b);//overload2
	 }
	
}
	
	class child extends base2{
		 child(){
			 System.out.println("this is child constructer");
		 }
		 child(int a,int b,int c){
			 super (a,b);//this will run first a and b
			 System.out.println("this is child class with value of c:"+c);
		 }
	 }

public class InheritanceConstructor {
public static void main(String[]args) {
	//base2 b=new base2(); // this will run both base class and base2 constructor with a
	//base2 b=new base2 (3,9); //no this will run constructer will value
	 child c=new child(2,3,4);//this will run  child with the overload two constructer
}
}
