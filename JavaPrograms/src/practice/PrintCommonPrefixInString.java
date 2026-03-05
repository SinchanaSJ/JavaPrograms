package practice;

public class PrintCommonPrefixInString {

		public static String compareString(String s1, String s2) {
			int n1=s1.length();
			int n2=s2.length();
			String res="";
			for(int i=0, j=0; i<n1 && j<n2;i++,j++) {
				if(s1.charAt(i)!=s2.charAt(j))
					break;
				res=res+s1.charAt(i);
			}
			return res;
		}
		
		public static String commonString(String [] str) {
			int n=str.length;
			String prefix=str[0];
			for(int i=0; i<n; i++) {
				prefix=compareString(prefix, str[i]);
			}
			return prefix;
		}
		public static void main(String[] args) {
		    String [] str= {"flower","flow","floyd"};
		    String ans=commonString(str);
		    System.out.println(ans);
		    
		}
}