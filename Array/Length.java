package Array;
import java.util.Scanner;
public class Length {
	public static void main(String[]args) {
		int marks[]= {10,20,30,40};
		System.out.println(marks.length+"\n");//to check length of any thing int,string,float
		for(int i=0;i<marks.length;i++) {//this wil print in order wise cause it run from 0 to 3
			System.out.println(marks[i]);//and length is upto 4
		}
		//reverse order
		System.out.println("\n");
		for(int i=marks.length-1;i>=0;i--) {//here length-1 because it will run from 3
			System.out.println(marks[i]);
		}
		
	}

}
