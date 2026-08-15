package LOOP;

public class Break {
public static void main(String[]args) {
	int i=1;
	for(i=1;i<=10;i++) {
		System.out.println(i);
		if(i==4) {
			System.out.println("Loop ends here");
			break;//THIS IS USE TO EXIT FROM LOOP WITHOUT RUNNING 4
		}
		
	}
}
}
