//Positive, Negative, or Zero
package conditional;
import java.util.Scanner;
public class IfElse {

	public static void main(String[]args) {
		Scanner f=new Scanner(System.in);
		System.out.println("Enter a number to check wether number is negative,positive or zero:");
		int a=f.nextInt();
		if(a==0) {
			System.out.println("Number is zero!");
		}
		else if (a<0) {
			System.out.println("Negative number!");
		}
		else {
			System.out.println("Positive number:");
		}
	}
}
