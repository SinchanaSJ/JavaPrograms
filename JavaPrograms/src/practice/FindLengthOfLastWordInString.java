package practice;

public class FindLengthOfLastWordInString {
	public static void main(String[] args) {
		String s="Hello World hey";
		String[] str = s.split(" ");
		int len=str[str.length-1].length();
		System.out.println(len);
		
	}

}
