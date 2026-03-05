package practice;

public class MaxDifference {

	public static void main(String[] args) {
		int[] a= {10,23,21,2,9};
		int max=0;
		for(int i=0;i<a.length;i++) {
			for(int j=0;j<a.length;j++) {
				int diff=a[i]-a[j];
				if(diff>max) {
					max=diff;
				}
			}
		}
		System.out.println(max);
	}

}
