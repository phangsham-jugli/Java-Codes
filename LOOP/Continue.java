package LOOP;

public class Continue {
	public static void main(String[]args) {
		int i=1;
		for(i=1;i<=10;i++) {
			if(i==3) {
				continue;//This will leave the 3 and run 4
			}
			System.out.println(i);
		}
	}

}
