package com.LinkedListww;

import java.util.Arrays;
import java.util.LinkedList;

public class InsertAtSpecfication {
	public static void main(String []args) {
		LinkedList<String> cities = new LinkedList<>(Arrays.asList("Delhi", "Mumbai", "Chennai"));
		cities.add(1, "Pune");
	    System.out.println(cities);
	}

}
