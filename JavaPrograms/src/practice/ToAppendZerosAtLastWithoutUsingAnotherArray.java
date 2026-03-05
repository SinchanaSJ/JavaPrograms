package practice;

public class ToAppendZerosAtLastWithoutUsingAnotherArray {

	public static void main(String[] args) {
		int[] a= {1,4,0,6,7,8,0,9,8};
		int n=a.length;
		for(int i=0; i<n-1; i++) {
			for(int j=i+1; j<n-1; j++) {
				if(a[j]==0) {
					int temp=a[j];
					a[j]=a[j+1];
					a[j+1]=temp;
				}
			}
		}
		for(int i=0; i<n; i++) {
			System.out.print(a[i]+" ");
		}
	}
}