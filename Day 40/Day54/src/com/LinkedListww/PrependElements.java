package com.LinkedListww;

import java.util.Arrays;
import java.util.LinkedList;

public class PrependElements {
	public static void main(String []args) {
		LinkedList<Integer> scores = new LinkedList<>(Arrays.asList(75, 82, 90));
		scores.add(0, 60);
		System.out.println(scores);
	}

}
