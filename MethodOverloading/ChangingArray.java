package MethodOverloading;

public class ChangingArray {
	static void change( int arr[]) {
		arr[0]=45;

		}
	
	public static void main(String[]args) {
		int marks[]= {1,2,3,4,5};
		change(marks);
		System.out.println("The value of array at 0 position is:"+marks[0]);
		
		
	}

}
