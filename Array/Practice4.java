package Array;
import java.util.Scanner;
public class Practice4 {
	public static void main(String[]args) {
		Scanner s=new Scanner(System.in);
		int a,b,c,d;
		System.out.println("Enter the matrce row:");
		 a=s.nextInt();
		System.out.println("Enter the matrice column:");
		b=s.nextInt();
		
		int arr1[][]=new int [a][b];	
		int arr2[][]=new int [a][b];
		int sum[][]=new int [a][b];
        /*if(arr1[i][j]!=arr2[k][l]) {
		 System.out.println("Invalid");
		 break;
		 
		}*/
		System.out.println("Enter the element of first matrices:");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr1[i][j]=s.nextInt();
				
			}
		}
		System.out.println("Enter the element of second matrices:");
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				arr2[i][j]=s.nextInt();
				
			}
		}
		
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				sum[i][j]=arr1[i][j]+arr2[i][j];
			}
		}
		for(int i=0;i<a;i++) {
			for(int j=0;j<b;j++) {
				System.out.print(sum[i][j]+" ");
			}
			System.out.println("\n");
		}
	  
	}

}
