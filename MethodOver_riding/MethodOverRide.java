package MethodOver_riding;
class A{
	public int Method1() {
		return 1;
	}
	
	public void Method2() {
		System.out.println("this is method 2 of class a");
		}
	
}
class B extends A{
	public int  Method1() {//method override argumet list should be same
		return 3;
	}
	public void Method2() {// this is called method override cause it is already in class a 
		System.out.println("this method 2 of class b");
	}
	
}
public class MethodOverRide {
	public static void main(String[]args) {
		B b=new B();
		b.Method2();//this cann call both class a and b but for now b cause in b there is method2
		System.out.println(b.Method1());
	}

}
