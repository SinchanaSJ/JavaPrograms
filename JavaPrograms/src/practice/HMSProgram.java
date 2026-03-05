package practice;

public class HMSProgram {

	public static void main(String[] args) {
		int n=3675;//seconds given
		int h=0, m=0;
		if(n>=3600) {
			h=n/3600;
			n=n%3600;
		}
		if(n>=60) {
			m=n/60;
			n=n%60;
		}
		System.out.println(h+":"+m+":"+n);
	}

}
