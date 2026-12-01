package com.Array;

import java.util.ArrayList;

public class PracticeArry {
	public static void main(String []args)
	{
		ArrayList<String>a1= new ArrayList<>();
		a1.add("Akash");
		a1.add("Akash");
		System.out.println("Original List: "+a1);
		a1.add(1,"For");
		System.out.println("After adding elements at index 1: "+ a1);
				a1.remove(0);
				System.out.println("Elements removed from index 0: "+ a1);
				a1.remove("Akash");
				System.out.println("Elments Akash removed: "+a1);
				a1.set(0,"GFG");
				System.out.println("List after updation p "+a1);
	}
}
