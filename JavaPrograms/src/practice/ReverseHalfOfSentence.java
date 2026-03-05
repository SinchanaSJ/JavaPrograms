package practice;

public class ReverseHalfOfSentence {

	public static void main(String[] args) {
		String s="I am in India"; //o/p: I am ni aidnI
		String [] str=s.split(" ");
		String fs="";
		String ls="";
		for(int i=0;i<str.length;i++){
		    String rev="";
		    if(i>=str.length/2){
		        String st=str[i];
		        
		        for(int j=0;j<st.length();j++){
		            rev=st.charAt(j)+rev;
		        }
		    }
		    else{
		        fs=fs+str[i];
		    }
		    fs=fs+rev+" ";
		}
		System.out.println(fs);
	}
}
