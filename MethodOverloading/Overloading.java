package MethodOverloading;

//METHOD OVERLOADING MEANS USING TWO OR MORE METHOD WITH SAME NAMAE BUT DIFFERENT parameters
public class Overloading {
	static void rr() {
		System.out.println("hello");
		
	}
	static void rr(int a) {
		System.out.println("helllo phangs:");
	}
	static int rr (int a,int b) {
		int sum;
		sum=a+b;
		return sum;
	}

	public static void main(String[]args) {
		int a=20;//argument are real number;
		int b=9;
		rr();
		rr(a);
		int result=rr(a,b);
		System.out.println("sum is:"+result);
	}
}
