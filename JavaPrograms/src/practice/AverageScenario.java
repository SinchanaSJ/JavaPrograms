package practice;

import java.util.Scanner;

public class AverageScenario {

	public static void main(String[] args) {
		Scanner sc= new Scanner(System.in);
		System.out.println("Enter the name: Krishna, Arjun, Malika");
		String name=sc.next().toLowerCase();
		if(name.equals("arjun")) {
			System.out.println((55+78+45)/3);
		}
		else if(name.equals("krishna")) {
			System.out.println((34+67+67.5)/3);
		}
		else if(name.equals("malika")) {
			System.out.println((56+87+45)/3);
		}
	}

}
