package ObjectOriented;
class Rectangle{
	int length;
	int breadth;
	public void setLength(int n) {
	 length=n;	
	}
	public void setBreadth(int n) {
		breadth=n;
	}
	 public int area(){
		 
		 return length*breadth;
	 }
	 public int perimeter() {
		 
		 return 2*(length+breadth);
	 }
	 
	 public void hello() {
		 System.out.println("Thank you!");
	 }
}

public class PracticeSet4 {
	public static void main(String[]args) {
		Rectangle r=new Rectangle();
		r.setLength(4);
		r.setBreadth(6);
	    r.hello();
		System.out.println("area:"+r.area());
		System.out.println("perimeter:"+r.perimeter());
		
		
		
	}

}
