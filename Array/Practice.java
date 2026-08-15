package Array;
import java.util.Scanner;
public class Practice {
	public static void main(String[]args) {
	Scanner s=new Scanner(System.in);
	int i;
    System.out.println("Enter the size of array:");
    int n=s.nextInt();
    int arr[]=new int[n];//Declaring array method
    System.out.println("Enter the element of array:");
    for(i=0;i<n;i++) {
    	arr[i]=s.nextInt();
    }
    System.out.println("Your Array element are:");
    for(i=0;i<n;i++) {
    	System.out.println(arr[i]);
    }
	}
}
