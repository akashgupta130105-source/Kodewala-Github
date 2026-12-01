package com.LinkedListww;

import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class BulkInsertion {
	public static void main(String []args) {
		LinkedList<String> days = new LinkedList<>(Arrays.asList("Mondey", "Friday"));
		LinkedList<String> midweek = Arrays.asList("Tuesday", "Wednesdy", "Thursday");
		int position =1;
		days.addAll(5, "Saturday");
		
		}

}
