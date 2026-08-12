package conditional;
import java.util.Scanner;
public class And {

		public static void main(String[] args) {
			Scanner s=new Scanner(System.in);
			System.out.println("Enter the value a:");
			int a=s.nextInt();
			System.out.println("Enter the value b:");
			int b=s.nextInt();
			if(a>13 || b>33) {
				System.out.println("Yeah!");
			}
			else {
				System.out.println("Nope!");
			}

		}

	}
