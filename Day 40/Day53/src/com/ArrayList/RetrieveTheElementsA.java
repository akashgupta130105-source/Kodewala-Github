package com.ArrayList;

import java.util.ArrayList;

public class RetrieveTheElementsA {
	public static void main(String []args) {
		ArrayList<String> colors= new ArrayList<String>();
		colors.add("Red");
		colors.add("Green");
		colors.add("Blue");
//		System.out.println(colors);
		try {
        colors.get(3);
		}
		catch(IndexOutOfBoundsException e){
			System.out.println("Index 3 is out of bounds for this list. ");
			
		}
		
	}

}
