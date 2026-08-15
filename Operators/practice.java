//practice
package Operators;
import java.util.Scanner;


public class practice {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the value of v:");
		int v=s.nextInt();
        System.out.println("Enter the value of u:");
        int u=s.nextInt();
        System.out.println("Enter the value of a:");
        int a=s.nextInt();
        System.out.println("Enter the valur of s:");
        int t=s.nextInt();
	    float result=(float)(v*v-u*u)/(2*a*t);// i have  written (float) becaulse to give result float
	    
	    System.out.println(result);
		
	

	}

}
