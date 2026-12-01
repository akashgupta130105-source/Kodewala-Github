package com.ArrayList;

import java.util.ArrayList;

public class CopyArrayList {
	public static void main(String []args) {
		ArrayList<String> original = new ArrayList<String>();
		original.add("A");
		original.add("B");
		original.add("C");
		System.out.println(original);
		ArrayList<String> Copy = new ArrayList<String>(original);
		System.out.println(Copy);
		
		
	}

}
