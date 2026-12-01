package com.LinkedList;

public class Gfg {
//    function to traverse and print the singly linked list
	static void traverseList(Node head) {
		if(head == null) {
			System.out.println();
			return;
		}
		System.out.println(head.data);
		if(head.next != null) {
			if(head.next != null) {
				System.out.println(" -> ");
			}
			
		}
	}
}
