package practice;

public class PatternUsingSingleLoop {

	public static void main(String[] args) {
		int n=5;
		for (int i = 0,j=0; i < n;) {
			if(i+j<=n-1) {
				System.out.print("* ");
				j++;
			}
			else {
				System.out.println();
				j=0;
				i++;
			}
		}
	}

}
					