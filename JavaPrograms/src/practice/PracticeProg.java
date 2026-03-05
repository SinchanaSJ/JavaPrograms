package practice;

public class PracticeProg {

	public static void main(String[] args) {
        int[] a={1,1,1,1,1,1,1};
        int max=0;
        for(int i=0;i<a.length;i++){
        	int count=0;
            for(int j=0;j<a.length;j++){
                if(a[i]==a[j]){
                    count++;
                }
            }
            if(count>max) {
            	max=count;
            }
        }
        System.out.println(max);
    }
}


