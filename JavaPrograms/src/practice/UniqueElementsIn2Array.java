package practice;

import java.util.Map;
import java.util.TreeMap;

public class UniqueElementsIn2Array {

	public static TreeMap<Integer, Integer> printUnique(int[] a, TreeMap<Integer, Integer> map){
        for(int i=0;i<a.length;i++){
            if(map.containsKey(a[i])){
                map.put(a[i],map.get(a[i])+1);
            }
            else{
                map.put(a[i],1);
            }
        }
        return map;
    }
    public static void main(String[] args) {
        TreeMap<Integer, Integer> map=new TreeMap<>();
        int[] a={10,20,30,40,50,60};
        int[] b={20,25,30,40,50,65,70};
        printUnique(a, map);
        printUnique(b, map);
        for(Map.Entry<Integer, Integer> e: map.entrySet()) {
        	if(e.getValue()==1) {
        		System.out.print(e.getKey()+" ");
        	}
        }
    }
}
