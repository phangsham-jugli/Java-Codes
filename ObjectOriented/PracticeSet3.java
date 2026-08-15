//program a class name rectangle initialize it side and find area and perimeter
package ObjectOriented;
class rectangle{
	int side;
	public void setSide(int n) {
		side=n;
	}
	
	public int area() {
		return side*side;
	}
	public int perimeter() {
		return 4*side;
	}
	
}
public class PracticeSet3 {
public static void main(String[]args) {
	rectangle r=new rectangle();
	r.setSide(4);
	System.out.println(r.area());
	System.out.println(r.perimeter());
}
}
