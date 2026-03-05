package practice;

import java.util.Arrays;

public class AnagramInOneSentence {

	public static void main(String[] args) {
		String s="forhhhrofuujorf";
		String s1="for";
		int count=0;
		char[] b = s1.toCharArray();
		for(int i=0;i<=(s.length()-s1.length());i++) {
			String s2=s.substring(i, i+(s1.length()));
			char[] a = s2.toCharArray();
			Arrays.sort(a);
			if(Arrays.equals(a, b)) {
				count++;
			}
		}

		System.out.println("for anagram occurance " +count);
	}
}