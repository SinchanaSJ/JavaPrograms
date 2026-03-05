package practice;

import java.util.ArrayList;

public class CheckBalancedString {

	public static void main(String[] args) {
		String s="[{}]";
		char[] ch=s.toCharArray();
		ArrayList<Character> a=new ArrayList<Character>();
		for (int i = 0; i < ch.length; i++) {
			if(a.size()!=0 && (ch[i]==']' && a.get(a.size()-1)=='[' ||
					ch[i]==')' && a.get(a.size()-1)=='(' || 
					ch[i]=='}' && a.get(a.size()-1)=='{')) {
				
				a.remove(a.size()-1);
			}
			else {
				a.add(ch[i]);
			}
		}
		if(a.size()==0) {
			System.out.println("Balanced String");
		}
		else {
			System.out.println("Not a Balanced String");
		}
	}

}
