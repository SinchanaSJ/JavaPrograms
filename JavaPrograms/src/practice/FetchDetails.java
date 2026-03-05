package practice;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;

public class FetchDetails {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter Account Number");
		String ac=sc.next();
		System.out.println("Enter the detail need to be displayed: Post Code, First name, Last name");
		String det = sc.next();
		addDetails(ac,det);
	}
	
	public static void addDetails(String ac, String det) {
		Map<String, Map<String,String>> map1= new HashMap<>();
		Map<String, String> map2= new HashMap<String, String>();
		map2.put("FirstName", "Hermoine");
		map2.put("LastName", "Granger");
		map2.put("PostCode", "E859AB");
		map1.put("100110021003", map2);
		
		Map<String, String> map3= new HashMap<String, String>();
		map3.put("FirstName", "Harry");
		map3.put("LastName", "Potter");
		map3.put("PostCode", "E725JB");
		map1.put("100410051006", map3);
		
		Map<String, String> map4= new HashMap<String, String>();
		map4.put("FirstName", "Ron");
		map4.put("LastName", "Weasly");
		map4.put("PostCode", "E55555");
		map1.put("100710081009", map4);
		
		for(Entry<String, Map<String, String>> m1:map1.entrySet()) {
			if (m1.getKey().equals(ac)) {
                String data = m1.getValue().get(det);
                System.out.println(data);
            }
			}
		}
}