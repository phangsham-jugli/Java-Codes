package Switch;
import java.util.Scanner;

public class calculator {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the value of a:");
		int b=s.nextInt();
		System.out.println("Enter the value of b:");
		int c=s.nextInt();
		
		System.out.println("Ether the character operator:");
		char a=s.next().charAt(0);// this method is use to read char
		switch(a){
			case '+':
				int sum=b+c;
				System.out.println(sum);
				break;
			case '/':
				int div=b%c;
				System.out.println(div);
				break;
			case '*':
				int mul=b*c;
				System.out.println(mul);
				break;
			case '-':
				int min=b+c;
				System.out.println(min);
				break;
			default:
				System.out.println("Invalid!");
		
		
		}
	}

}
