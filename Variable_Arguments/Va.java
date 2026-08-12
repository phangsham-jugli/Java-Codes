package Variable_Aguments;
import java.util.Scanner;
public class Va {
	//static int add (int a,int b) {
		//return a+b;	
	//}
	static int add(int ...arr) {
		int sum=0;
		for(int element:arr) {
			sum=element +sum;
		}
		return sum;//this will return ever integer addition for any number
	}
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		int x=9;
		int y=8;
		int z=5;
		int r=4;
		int result=add(x,y);
		System.out.println("the sum is :"+result);
		
		System.out.println("the sum is:"+add(x,y,z));
		System.out.println("the sum is :"+add(x,y,z,r));
		//this is only return two integer addition
		//so for three integer we need to make another method so here concept of variable argument is introduce
		
		
	}

}
