package Methods;
import java.util.Scanner;
public class Methd {
	static int add(int x,int y) {//static needed to be called from main
		int z;
		if(x>y) {
			z=x+y*3;
		}
		else {
			z=x+y;
		}
		return z;
	}
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number:");
		int a=s.nextInt();
		System.out.println("Enter the 2nd number:");
		int b=s.nextInt();
		int c=add(a,b);
		System.out.println("output is:"+c);
	}
	

}
