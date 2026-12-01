package com.ArrayList;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratingElements {
	public static void main(String []args) {
		ArrayList<String> fruits= new ArrayList<String>();
		fruits.add("Apple");
		fruits.add("Banana");
		fruits.add("Cherry");
		for(int i =0; i<fruits.size(); i++) {
			System.out.println(fruits.get(i));
		}
			
		for(String fru : fruits) {
			System.out.println(fru);
		}
		Iterator<String> fru=  fruits.iterator();
		while(fru.hasNext()) {
			String ak= fru.next();
			System.out.println(ak);
		}
		
		
		
	}

}
