package practice;

public class FetchLongestSmallestWordInTheSentence {

	public static void main(String[] args) {
		String s="Write your code in this run editor and press";
		String[] str=s.split(" ");
		String max=str[0];
		String min=str[0];
		for (int i=0;i<str.length ;i++ ){
		    if(str[i].length()>max.length()){
		        max=str[i];
		    }
		    if(str[i].length()<min.length()){
		        min=str[i];
		    }
		}
		System.out.println(max);
		System.out.println(min);
	}
}
