package com.LinkedListww;

import java.util.LinkedList;

public class Driver {
	public static void main(String []args) {
//		Creating linkedlist which can store an elements
		LinkedList<String> list = new LinkedList<String>();
//		storing elements
		list.add("BLR");
		list.add("CH");
		list.add("HYD");
		list.add("MYSORE");
		list.add("DL");
		list.add("CG");
		list.add("AHM");
		list.add("AHM");
//		eight method we apply till here so our modCount is eight
		System.out.println(list);
	}

}
