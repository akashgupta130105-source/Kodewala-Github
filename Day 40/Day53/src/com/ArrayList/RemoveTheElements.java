package com.ArrayList;

import java.util.ArrayList;

public class RemoveTheElements {
	public static void main(String []args) {
		ArrayList<Double> values = new  ArrayList<Double>();
		values.add( 1.5);
		values.add(2.5);
		values.add(3.5);
		values.add(4.5);
		System.out.println(values);
		values.remove(2);
		System.out.println(values);
		
		
	}

}
