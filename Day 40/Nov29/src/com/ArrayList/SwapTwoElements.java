package com.ArrayList;

import java.util.ArrayList;
import java.util.Collections;

public class SwapTwoElements {
	public static void main(String []args) {
		ArrayList<String> items = new ArrayList<String>();
		items.add("A");
		items.add("B");
		items.add("C");
		items.add("D");
	    Collections.swap(items, 1, 3);
	    System.out.println("Swapped = "+ items);
	}

}
