package com.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class Driver {
	public static void removeLongStrings(ArrayList<String> list,int maxlen) {
		list.removeIf(s -> s.length() >maxlen);
		}
	
	public static void main(String []args) {
		ArrayList<String> words =  new ArrayList<>(
				Arrays.asList("Java", "ArrayList","List","Collection")
				);
		
		System.out.println(words);
		
		removeLongStrings(words,9);
		System.out.println(words);
		removeLongStrings(words,4);
		System.out.println(words);
		
		
	}

}
