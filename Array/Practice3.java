package Array;

public class Practice3 {
public static void main(String[]args) {
	int marks[]= {60,70,75,99,68,20};
	float average;
	int total=0;
	for(int element:marks) {
		total=total+element;
		
	}
	average=(float)total/marks.length;
	System.out.println("Average marks is :"+average);
	
}
}
