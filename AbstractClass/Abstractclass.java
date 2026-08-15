package AbstractClass;
abstract class Parent{
	public void Her() {
		System.out.println("hiii");
	}
	public void Hello() {
		System.out.println("kaise hai");
	}
	abstract public void greet();//this is use for make other class with help of this
}

class Child extends Parent{
	public void greet() {
		System.out.println("this is due to abstract");
	}
}

abstract class Child2 extends Parent{
	public void greet() {
		System.out.println("inside child2");
	}
}
public class Abstractclass {
	public static void main(String[]args) {
		//Parent p=new Parent(); cannot be done cause this is abstract
		Child c=new Child(); //this can be done cause this has use abstract class
	    c.greet();
	    c.Her();
	    c.Hello();
	}

}
