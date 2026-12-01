package com.LinkedListww;





import java.util.Arrays;
import java.util.LinkedList;
import java.util.ListIterator;

public class IterateFromPosition {
	public static void main(String []args) {
		LinkedList<String> colors = new LinkedList<String>(Arrays.asList("Red", "Green","Yellow","Purple"));
		int startPosition =2;
		ListIterator<String> iterator = colors.listIterator(startPosition);
		while(iterator.hasNext()) {
			System.out.println(iterator.next());
		}
	}

}
