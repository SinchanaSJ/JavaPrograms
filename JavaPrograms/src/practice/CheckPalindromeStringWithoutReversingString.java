package practice;

public class CheckPalindromeStringWithoutReversingString {

	public static void main(String[] args) {
		String s="malayalam";
		int count=0;
		int j=s.length()-1;
		for(int i=0;i<s.length()/2 && j>=s.length()/2;){
		    if(s.charAt(i++)==s.charAt(j--)){
		        count++;
		    }
		}
		if(count==s.length()/2) {
		    System.out.println("Palindrome");
		}
		else {
			System.out.println("Not a Palindrome");
		}
	}

}
