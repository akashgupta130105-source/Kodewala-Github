package com.ArrayList;

import java.util.ArrayList;

public class UpdateAnElements {
	public static void main(String []args) {
		ArrayList<String> colors= new ArrayList<String>();
		colors.add("Red");
		colors.add("Green");
		colors.add("Blue");
		colors.set(0, "Crimson");
		System.out.println(colors);
	}

}
