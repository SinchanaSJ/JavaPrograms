package practice;

import java.util.TreeMap;
import java.util.TreeSet;

public class AnagramInASentence {

	public static void main(String[] args) {
		String str1="I am too busy in weekends";
		String str2="in weekends I am too busy";
		String[] s1 = str1.split(" ");
		String[] s2 = str2.split(" ");
		TreeSet<String> set1= new TreeSet<String>();
		TreeSet<String> set2= new TreeSet<String>();
		for(int i=0; i<s1.length;i++) {
			set1.add(s1[i]);
		}
		for(int i=0; i<s2.length;i++) {
			set2.add(s2[i]);
		}
		if(set1.equals(set2)) {
			System.out.println("True");
		}
		else {
			System.out.println("False");
		}
		
	}

}
