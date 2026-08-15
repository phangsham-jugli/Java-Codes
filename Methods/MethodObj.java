package Methods;
import java.util.Scanner;
public class MethodObj {
 int sub(int x,int y) {
	 int z;
	 if(x>y) {
		 z=x-y;
	 }
	 else {
		 z=y-x;
	 }
	 return z;
 }
	 public static void main(String[]args) {
		 Scanner s=new Scanner(System.in);
		 System.out.println("Enter an number:");
		 int a=s.nextInt();
		 System.out.println("Enter 2nd numer:");
		 int b=s.nextInt();
		 MethodObj obj=new MethodObj();//creating obj
		 //this is use when static is not written in method
		//due to obj everyone will have their own methood
		 int c=obj.sub(a,b);
		 System.out.println("Difference is :"+c);
	 }
 
}
