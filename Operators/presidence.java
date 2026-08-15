package Operators;

public class presidence{
	
	public static void main (String[]args) {
		//presidence-means to look for the higest preference so here divide ,multiplication has high preference then +,-
		int a=3*4-32/2;
		/*
		 12-16
		 -4
		 */
		System.out.println(a);
		//associative mean if there is both / and * it will go from left to right
		
		int b=64/2-3*4;
		/*
		 32-12
		 20
		 */
		System.out.println(b);
	}
	
}