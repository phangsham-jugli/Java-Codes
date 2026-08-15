package ObjectOriented;
class cellphone {
	public void vibrating() {
		
		System.out.println("phone is vibrating...");
	}
	public void ringing() {
		
		System.out.println("phone is ringing....");
	}
}

public class PracticeSet2 {
public static void main(String[]args) {
	cellphone c=new cellphone();
	c.vibrating();
	c.ringing();
	
}
}
