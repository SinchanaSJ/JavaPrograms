package practice;

public class LongestSubstring {

	public static void main(String[] args) {
		String s="ayamalayalammadam";
		int len=0;
		String max="";
		for (int i = 0; i < s.length(); i++) {
			for (int j = i+1; j <=s.length(); j++) {
				String str=s.substring(i,j);
				if(str.length()>len) {
					len=str.length();
					max=str;
				}
			}
		}
		System.out.println(max);
	}

}
