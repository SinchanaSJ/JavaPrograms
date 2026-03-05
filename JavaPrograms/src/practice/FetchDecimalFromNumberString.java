package practice;

public class FetchDecimalFromNumberString {

	public static void main(String[] args) {
		String s="123.23";
		String[] st = s.split("\\.");
		String str=st[1];		
		int n=Integer.parseInt(str);
		System.out.println(n);
	}

}
