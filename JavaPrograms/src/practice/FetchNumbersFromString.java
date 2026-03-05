package practice;

import java.util.ArrayList;

public class FetchNumbersFromString {
	public static void main(String[] args) {
		String s="26aug2024time10hour50min33sec34";
//		ArrayList<String> a=new ArrayList<>();
		ArrayList<Integer> a=new ArrayList<>();
		int tsum=0;
		for(int i=0;i<s.length();i++){
		    if(s.charAt(i)>='0' && s.charAt(i)<='9'){
		        int num=s.charAt(i)-48;
		        tsum=tsum*10+num;
		    } 
		    else{
		        if(tsum!=0)
		        a.add(tsum);
		        tsum=0;
		    }
		}
		a.add(tsum);
	    System.out.println(a);
		
//		========================================================================
//		String str="";
//		for (int i = 0; i < s.length(); i++) {
//			 if(s.charAt(i)>='0' && s.charAt(i)<='9'){
//				 str=str+s.charAt(i);
//			 }
//			 else if(str.length()>=1){
//				 
//				 a.add(str);	 
//				 str="";
//			 }
//		}	 
//		a.add(str);
//		System.out.println(a);
}
}
	