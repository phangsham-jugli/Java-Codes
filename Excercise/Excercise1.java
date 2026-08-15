//to take student 5 subject marks and give the percentage
package Excercise;
import java.util.Scanner;

public class Excercise1 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the marks of subject one:");
		int a=s.nextInt();
		System.out.println("enter the marks of subject two:");
		int b=s.nextInt();
		System.out.println("entr the marks of subject three:");
		int c=s.nextInt();
		System.out.println("enter the marks of subject four:");
		int d=s.nextInt();
		System.out.println("enter the marks of subject five:");
		int e=s.nextInt();
		int total=a+b+c+d+e;
		float f=(total*100)/500.0f;
		System.out.println("percentage is: "+f);
		

	}

}
