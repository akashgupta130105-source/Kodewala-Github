package com.LinkedListww;

import java.util.Arrays;
import java.util.LinkedList;

public class AppendElements {
	public static void main(String []args) {
		LinkedList<String> fruits = new LinkedList<>(Arrays.asList(" Apple ", "Banana", "Mango"));
		fruits.add("Orange");
		System.out.println(fruits);
	}

}
