package practice;

public class PalindromeTrianglePattern {

	public static void main(String[] args) {
		int n=4;
		int sp=n-1;
		int str=1;
		for(int i=0;i<n;i++) {
			int k=1;
			for(int j=0;j<sp;j++) {
				System.out.print("  ");
			}
			for(int j=0;j<str;j++) {
				System.out.print(k +" ");
				if(j<str/2) {
					k++;
				}
				else {
					k--;
				}
			}
			System.out.println();
			sp--;
			str=str+2;
		}
	}
}
