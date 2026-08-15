package AccessModifier;
class Cylinder{
	private int radius;
	private int height;
	public void setRadius(int n) {
		radius=n;
	}
	public int getRadius() {
		
		return radius;
	}
	
	public void setHeight(int n) {
		height=n;
	}
	public int getHeight() {
		
		return height;
	}
	
	
}

public class PracticeSet {
	public static void main(String[]args) {
	Cylinder c=new Cylinder();
	c.setRadius(5);
	c.setHeight(12);
	System.out.println(c.getRadius());
	System.out.println(c.getHeight());
		
		
	}

}
