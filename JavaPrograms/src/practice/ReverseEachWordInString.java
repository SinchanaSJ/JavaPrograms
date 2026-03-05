package practice;

public class ReverseEachWordInString {
	public static void main(String[] args) {
		String s="My name is Samuel";
	    String[] str=s.split(" ");
	    String temp="";
	    for(int i=0;i<str.length;i++){
	        String st="";
	        String s1=str[i];
	        for(int j=0;j<s1.length();j++){
	            st=s1.charAt(j)+st;
	        }
	        temp=temp+st+" ";
	    }
	    System.out.println(temp);

	}
}
