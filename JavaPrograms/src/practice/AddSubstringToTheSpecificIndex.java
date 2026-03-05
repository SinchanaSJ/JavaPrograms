package practice;

import java.util.Scanner;

public class AddSubstringToTheSpecificIndex {

	public static void main(String[] args) {
		String s="HelloWorld";
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the index where string needs to be added");
		int n=sc.nextInt();
		System.out.println("Enter the string that needs to be added");
		String str=sc.next();
		String fs="";
		String ls="";
		int len=str.length();
		fs=fs+s.substring(0,n);
		ls=ls+s.substring(n,s.length());
		fs=fs+str+ls;
		System.out.println(fs);
	}

}
