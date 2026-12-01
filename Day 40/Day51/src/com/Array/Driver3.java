package com.Array;

import java.util.ArrayList;
import java.util.Collections;

public class Driver3 {
	public static void main(String []args) {
		ArrayList<String>a1=new ArrayList<String>();
		a1.add("Apple");
		a1.add("Banana");
		a1.add("Apple");
		Collections.sort(a1);
		System.out.println(a1);
	}

}
