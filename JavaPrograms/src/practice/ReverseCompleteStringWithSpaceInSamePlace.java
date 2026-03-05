package practice;

public class ReverseCompleteStringWithSpaceInSamePlace {

	public static void main(String[] args) {
		String s="I am from Banglore";
		String str="";
		int k=0;
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i)!=' ') {
				str=s.charAt(i)+str;
			}
		}
		for (int i = 0; i < s.length(); i++) {
			if(s.charAt(i)==' ') {
				System.out.print(" ");
			}
			else {
				System.out.print(str.charAt(k++));
			}
		}
	}

}
