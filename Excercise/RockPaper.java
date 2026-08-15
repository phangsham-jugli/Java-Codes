package Excercise;
import java.util.Scanner;
import java.util.Random;//for generating random number
public class RockPaper{
	public static void main(String[]args) {
		 Scanner s=new Scanner(System.in);
		 Random r=new Random();//initializing random number
		 
	
		 int userpoint=0;
		 int computerpoint=0;
		 int count=0;
		 while(count<3) {
			 System.out.println("1=Rock\n2=Paper\n3=Scissor\n");
			 System.out.println("Enter your choice:");
			 int userchoice=s.nextInt();
			 int computerchoice=r.nextInt(3)+1;
			 //computer will generate upto 0,1,2 so +1 to give 1,2,3
			 if (computerchoice==1) {
			 System.out.println("System chose Rock");
			 }
			 else if (computerchoice==2) {
				 System.out.println("System chose Paper");
			 }
			 else {
				 System.out.println("System chose Scissor");
			 }
		 if((userchoice==1 && computerchoice==3)||(userchoice==2 && computerchoice==1)
				 || (userchoice==3 && computerchoice==2)) {
			  userpoint++;
			 
		 }
		 else {
			 computerpoint++;
		 }
			count++;
			 
		 }
		 
		System.out.println("user points :"+userpoint);
		System.out.println("Computer points:"+computerpoint);
		if(userpoint==computerpoint) {
			System.out.println("MODI...");
		}
		else if(userpoint>computerpoint) {
			System.out.println("YOu won!");
		}
		 
		else {
			System.out.println("computer won!");
		}
	}
		 
	}
