package com.LinkedListww;

import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;

public class ReverseIterator {
	public static void main(String []args) {
		LinkedList<Integer> numbers = new LinkedList<Integer>(Arrays.asList(10, 20, 30, 40));
		Iterator<Integer> iterator = numbers.descendingIterator();
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}

}
