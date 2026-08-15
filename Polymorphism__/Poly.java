package Polymorphism__;

interface Camera{
	void takeSnap();
	void recordVideo();
	private void greet() {
		System.out.println("hello");//this can not be run on calling method or class but it will run on default method
	}
	//void recordIn4k(); this will show error so we use default
	default void recordIn4K() {//default method
		greet();
		System.out.println("Recording in 4K....");
	}
	
}
 
interface Wifi{
	String [] setNetwork();
	String getNetwork(String network);
}

class MycellPhone{
	void callNumber(int number) {
		System.out.println("calling:"+number);
	}
}
class SmartPhone extends MycellPhone implements Camera,Wifi{
	public  void takeSnap() {
		 System.out.println("Taking a snap");
	 }
	 
	public  void recordVideo() {
		 System.out.println("Video being recorded");
	 }
	 
	 public String [] setNetwork() {
		 System.out.println("getting list of network");
		 String[]networkList= {"samsung","samtesung"};
		 return networkList;
	 }
	 
	 public String getNetwork(String network) {
		 System.out.println("connecting to:" + network);
		 return network;
	 }
 }


public class Poly {
	public static void main(String[]args) {
		Camera c=new SmartPhone(); // this is smartphone but it will work option on camera other method will not work
		//c.SetNetwork(); --->not allow
		//SmartPhone s=new SmartPhone() but in this i can access all option
		c.recordIn4K();
	}
}


