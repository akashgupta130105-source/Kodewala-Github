package com.ArrayList;

import java.util.ArrayList;

public class CloneAnArraylist {
	public static void main(String []args) {
		ArrayList<String> original = new ArrayList<String>();
		original.add("X");
		original.add("Y");
		original.add("Z");
		@SuppressWarnings("unchecked")
		ArrayList<String> clone = (ArrayList<String>) original.clone();
		System.out.println("Clone = "+ clone);
	}

}
