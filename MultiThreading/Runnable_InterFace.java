package MultiThreading;

class MyThreadRunnable implements Runnable{
	public void run() {
		int i=0;
		while(i<200) {
		System.out.println("This is Runnable1 Thread");
		i++;
		}
	}
}

class MyThreadRunnable2 implements Runnable{
	public void run() {
		int i=0;
		while(i<200) {
		System.out.println("This is Runnable2 Thread");
		i++;
		}
	}
}

public class Runnable_InterFace {

	public static void main(String[] args) {
		
		MyThreadRunnable bullet1 =new MyThreadRunnable(); 
		Thread gun1=new Thread(bullet1);//we use this cause directly runnable does not work
		
		MyThreadRunnable2 bullet2 = new MyThreadRunnable2();
		Thread gun2=new Thread(bullet2);
		
		gun1.start();
		gun2.start();
		
	}

}
