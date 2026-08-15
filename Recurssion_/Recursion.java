package Recurssion_;
import java.util.Scanner;
public class Recursion {
	static int factorial(int n) {
		if(n==1||n==0) {
			return 1;
		}
		else {
			int result=n*factorial(n-1);//this is called recursion
			return result;
		}
	}
	
	static int normal_fact(int n) {
		if (n==1||n==0) {
			return 1;
		}
		else {
			int product=1;
			for(int i=1;i<n;i++) {
				product*=i;
			}
			return product;
		}
	}
	
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter the number to find factorial:");
		int a=s.nextInt();
		int result=factorial(a);//recursion
		int ans=normal_fact(a);
		System.out.println("factorial of number is :"+result);
		System.out.println("for loop factorial:"+ans);
		
	}
}
