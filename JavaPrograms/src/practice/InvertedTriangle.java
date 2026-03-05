package practice;

public class InvertedTriangle {

	public static void main(String[] args) {
		int n=4;
		int sp=0;
		int star=2*n-1;
		for (int i = 0; i < n; i++) {
			for (int j = 0; j < sp; j++) {
				System.out.print("  ");
			}
			for (int j = 0; j < star; j++) {
				System.out.print("* ");
			}
			
			System.out.println();
			star=star-2;
			sp++;
		}
	}

}
