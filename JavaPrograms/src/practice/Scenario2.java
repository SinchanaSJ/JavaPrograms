package practice;

import java.util.Scanner;

public class Scenario2 {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Account Number");
		String ac=sc.next();
		System.out.println("Enter the detail need to be displayed: Post Code, First name, Last name");
		String det = sc.next();
		if("100110021003".equals(ac)) {
			if("FirstName".equals(det)) {
				System.out.println("Hermoine");
			}
			else if("LastName".equals(det)) {
				System.out.println("Granger");
			}
			else if("PostCode".equals(det)) {
				System.out.println("E859AB	");
			}
			
		}
	}

}
