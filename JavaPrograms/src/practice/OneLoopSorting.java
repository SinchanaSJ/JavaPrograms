package practice;

public class OneLoopSorting {

	public static void main(String[] args) {
//	    int[] x={3,2,1,5,4};
//	    int n=x.length;
//	    int j = 0;
//int prevI = 0;
//   for(int i=0; i<n-1; i++)  
//    {
//        j++;
//        if( j < n)
//        {               
//            i = prevI;
//        }
//        else
//        {
//            j = i + 1;
//        }
//         
//        if(x[i] > x[j])  
//        {  
//            int temp = x[i]; 
//            x[i] = x[j]; 
//            x[j] = temp;
//        }           
//        prevI = i;
//         
//    }
//    for(int i=0;i<n;i++){
//        System.out.print(x[i]+" ");
//    }
		
		int[] a={3,2,1,5,4};
	    int n=a.length;
	    for(int i=0; i<n-1;){
	        if(a[i]>a[i+1]){
	            
	            int temp=a[i];
	            a[i]=a[i+1];
	            a[i+1]=temp;
	            i=0;
	        }
	        else{
	            i++;
	        }
	    }
	    for(int i=0;i<n;i++){
	        System.out.print(a[i]+" ");
	    }
	}
}
