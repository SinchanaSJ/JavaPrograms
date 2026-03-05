package practice;

import java.util.HashSet;

public class LargestSubstringWithoutDuplicates {

	public static void main(String[] args) {
		String s="aabcca";
		String str="";
		for(int i=0; i<s.length();i++) {
			for(int j=s.length(); j>=(i+1);j--) {
				String st=s.substring(i,j);
				HashSet<Character> set= new HashSet<>();
				for(int k=0;k<st.length();k++) {
					set.add(st.charAt(k));
				}
				if(st.length()==set.size()) {
					if(str.length()<st.length()) {
						str=st;
					}
				}
			}
		}
		System.out.println(str);

	}

}
