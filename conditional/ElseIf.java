package conditional;
import java.util.Scanner;

public class ElseIf {
	public static void main(String[]args) {
	Scanner s=new Scanner(System.in);
	
	System.out.println("Enter your age:");
	int a=s.nextInt();
	if(a>70) {
		System.out.println("Senior citizen");
	}
	else if(a>50) {
		System.out.println("Middle age:");
		
	}
	else if (a>18) {
		System.out.println("Youth");
	}
	else {
		System.out.println("Underage:");
	}
	
	
	}
}
