package com.Pracitce;

import java.util.ArrayList;

public class ArrayListe {
	public static void main(String []args) {
		ArrayList<Integer> no = new ArrayList<Integer>();
		no.add(1);
		no.add(2);
		no.add(3);
		no.add(4);
		no.add(5);
		no.set(3, 8);
		System.out.println(no);
	}

}
