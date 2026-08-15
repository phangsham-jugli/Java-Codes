package Interface;
interface Parent{
	void methd1();
	void methd2();
}

interface Child extends Parent{ //interface extend only work in interface in class it uses implements
	void methd3();
	void methd4();
}
class Sample{
	public void methd1() {
		System.out.println("methd1");
	}
	public void methd2() {
		System.out.println("methd2");
	}
	public void methd3() {
		System.out.println("methd3");
	}
	public void methd4() {
		System.out.println("methd4");
	}
	
}

public class Inheritance_Interface {
public static void main(String[]args) {
	Sample s=new Sample();
	s.methd1();
	s.methd2();
	s.methd3();
	s.methd4();
	
}
}
