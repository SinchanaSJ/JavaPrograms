package practice;

public class LongestSubstringPalindrome {

	public static void main(String[] args) {
		String s="ayamalayalammadam";
		int len=0;
		String max="";
		for(int i=0;i<s.length();i++) {
			for(int j=i+1;j<=s.length();j++) {
				String st=s.substring(i,j);
				//String rev="";
				 String rev=reverse(st);
				 if(rev.equals(st)) {
					 if(st.length()>len) {
						 len=st.length();
						 max=st;
					 }
				 }
				
			}
		}
		System.out.println(max);
	}
	public static String reverse(String s) {
		String r="";
		for (int i = 0; i < s.length(); i++) {
			r=s.charAt(i)+r;
		}
		return r;
	}

}
