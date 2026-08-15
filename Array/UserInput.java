package Array;
import java.util.Scanner;

public class UserInput {
	public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Ask user for size of array
        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();

        // Create array
        int arr[] = new int[n];

        // Taking input
        System.out.println("Enter " + n + " elements:");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Printing array elements
        System.out.println("Elements in the array are:");
        for(int i = 0; i < n; i++) {
            System.out.println(arr[i]);
        }

        sc.close();
    }

}
