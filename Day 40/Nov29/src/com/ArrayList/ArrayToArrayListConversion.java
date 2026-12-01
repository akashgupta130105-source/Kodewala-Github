package com.ArrayList;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToArrayListConversion {
	public static void main(String []args) {
		String[] array = {"Red", "Green", "Blue"};
		ArrayList<String> list = new ArrayList<>(Arrays.asList(array));
		System.out.println("List = "+ list);
	}

}
