package practice;

public class PrintCharacterForMentionedNumberOfTimes {

	public static void main(String[] args) {
	    String s="a20b2c4d3";
	    char[] ch=s.toCharArray();
	    for(int i=0;i<ch.length;i++){
	        if(ch[i]>='0' && ch[i]<='9'){
	            int n=ch[i]-48;
	            while(n>0){
	                System.out.print(ch[i-1]);
	                n--;
	            }
	        }
	    }
	}
}