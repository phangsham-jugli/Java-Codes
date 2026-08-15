package Array;
import java.util.Scanner;
public class TwoDimensional {
public static void main(String []args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter the row:");
	int a=sc.nextInt();
	System.out.println("Enter the column");
	int b=sc.nextInt();
	int arr[][]=new int[a][b];//declaring array method
	int i;
	int j;
	System.out.println("enter the element of matrices:");
	for(i=0;i<a;i++) {
		for(j=0;j<b;j++) {
			arr[i][j]=sc.nextInt();
		}
	}
	System.out.println("Here is Matrices:");
	for(i=0;i<a;i++) {
		for(j=0;j<b;j++) {
			System.out.print(arr[i][j]+" ");
			
		}
		System.out.println();
	}
}

}
