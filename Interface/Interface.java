package Interface;//we can create interface more then one
interface Bycycle{
	final int a=22; //final means now no one can change value of a in method
	void applyBreak(int decrement);
	void speedUp(int increment);
	
}

interface kya{
	void tata();
	void hello();
}

 class AvonCycle implements Bycycle,kya{
	void blowHorn() {
		System.out.println("Pooo........");
	}
	public void applyBreak(int decrement) {
		System.out.println("applying break");
	}
	public void speedUp(int increment) {
		System.out.println("applying speed");
	}
	public void hello() {
		System.out.println("hello");
		
	}
	public void tata() {
		System.out.println("tata");
	}
	
}

public class Interface {
	public static void  main (String[]args) {
		AvonCycle c=new AvonCycle();
		c.applyBreak(2);
		c.blowHorn();
		c.speedUp(7);
		System.out.println(c.a);
	}

}
