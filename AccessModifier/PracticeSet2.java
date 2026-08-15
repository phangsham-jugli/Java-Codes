package AccessModifier;

class Cylinder2{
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
	
	public double getVolume() {
		
		return Math.PI*radius*radius*height;
	}
	
	public double getSurfaceArea() {
		return 2*Math.PI*radius*height+2*3.14*radius*radius;
	}
	
	
}

public class PracticeSet2 {
	public static void main(String[]args) {
	Cylinder2 c=new Cylinder2();
	c.setRadius(5);
	c.setHeight(12);
	System.out.println(c.getRadius());
	System.out.println(c.getHeight());
	System.out.println("volume:"+c.getVolume());
	System.out.println("surface area:"+c.getSurfaceArea());
		
		
	}

}
