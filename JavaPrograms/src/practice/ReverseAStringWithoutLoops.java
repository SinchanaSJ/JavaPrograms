package practice;

public class ReverseAStringWithoutLoops {

	public static void reverseString(String s, int i) {
		if(i>=0) {
			System.out.print(s.charAt(i--));
			reverseString(s, i);
		}
	}
	public static void main(String[] args) {
		String s="abcd";
		reverseString(s,s.length()-1);
	}

}
