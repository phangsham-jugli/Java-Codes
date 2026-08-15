
package User_input;

import java.util.Scanner;
/*importing user scanner for user input */

public class input{
	public static void main(String[]args) {
    System.out.println("taking user input ");
    Scanner f= new Scanner(System.in);//this is for taking the user input or object 
    System.out.println("print the number 1:");
    //we can also check the number given by user is int or not
    // boolean b=f.hasNextInt() and we will print out b
    int a=f.nextInt();//declaration of first in put as a here we can use different litreals like float long short
    System.out.println("ente the number 2:");
    int b=f.nextInt();//declaration of second input as b
    
    int sum=a+b;
    System.out.println("the sum is :"+ sum);//using + sum to print the sum
	}
}
