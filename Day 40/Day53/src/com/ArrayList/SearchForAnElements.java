package com.ArrayList;

import java.util.ArrayList;

public class SearchForAnElements {
	public static void main(String []args) {
		ArrayList<String> items= new ArrayList<String>();
		items.add("Pen");
		items.add("Notebook");
		items.add("Eraser");
		String target="Notebook";
		if(items.contains(target)) {
			System.out.println(target+"\"at index "+items.indexOf(target));
		}
	}

}
