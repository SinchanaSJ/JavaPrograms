package practice;

public class PrimeNumberProg {

	public static void main(String[] args) {
		int num=5;
		int i=2;
		int count=0;
		while(i<=num/2) {
			if(num%i==0) {
				count++;
				break;
			}
			i++;
		}
		if(count==0)
	        System.out.println("Prime number");
	    else
	        System.out.println("Not a Prime number");
	}

}
