package com.LinkedListww;

import java.util.Arrays;
import java.util.LinkedList;

public class InserFirstAndLast {
	public static void main(String []args) {
		LinkedList<String> queue = new LinkedList<>(Arrays.asList("B", "C", "D"));
		queue.addFirst("A");
		queue.addLast("E");
		System.out.println(queue);
	}

}
