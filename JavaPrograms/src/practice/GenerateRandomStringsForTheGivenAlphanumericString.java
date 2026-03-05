package practice;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class GenerateRandomStringsForTheGivenAlphanumericString {

	public static void main(String[] args) {
		String s="je12nni56";
		int fact=1;
//		for(int i=1;i<=s.length();i++) {
//			fact=fact*i;
//		}
//		System.out.println(fact);
		List<String> l=Arrays.asList(s.split(""));
		Collections.shuffle(l);
		String ran="";
		for(String s1: l) {
			ran=ran+s1;
		}
		
	}

}
