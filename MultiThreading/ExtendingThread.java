package MultiThreading;

class MyThread extends Thread{
	public void run() {
		int i=0;
		while (i<200) {
			System.out.println("Iam Happy");	
			System.out.println("Thread 1 is running");	
			
			i++;
	   }
	}
}

class MyThread2 extends Thread{
	@Override
	public void run() {
		int i=0;
		while (i<200) {
			System.out.println("I am Sad");	
			System.out.println("Thread 2 is running");	
			
			i++;
	   }
	}
}

public class ExtendingThread {
public static void main (String[]args) {
	MyThread t1=new MyThread();
	MyThread2 t2=new MyThread2();
	t1.start(); //we use Start method to run the thread we can also use run method though we use start() function
	t2.start();
	
	
}
	
}

//IN ABOVE IF WE DONT USE MULTITHREADING I WILL RUN LIKE FIRST METHOD AFTER COMPLETION SECOND METHOD BUT HERE IT RUN BOTH IN SAME TIME

