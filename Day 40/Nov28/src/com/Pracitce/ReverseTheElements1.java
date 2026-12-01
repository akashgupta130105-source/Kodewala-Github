package com.Pracitce;

import java.util.ArrayList;
import java.util.Set;

public class ReverseTheElements1 {
	public static void main(String []args) {
		ArrayList<Integer> marks= new ArrayList<Integer>();
		marks.add(66);
		marks.add(56);
		marks.add(77);
		marks.add(88);
		marks.add(99);
		int left = 0;
		int right= marks.size()-1;
		while(left<right) //this line started the loop so
		{
		int temp=marks.get(left);
//		marks.get(left) retrieves the elements at index 0;
//		the value at index 0 is 66;
//		we store 66 inside the temporary variable 
		
		marks.set(left, marks.get(right));
//		marks.get(right) retrieves the value at index 4
//		The value is 50
//		marks.set(left, 99) replaces the value at index 0 with 50 
		marks.set(right,temp);
		
//		Put the original value on the right
		left++;
		right--;
		
		}
		System.out.println("Reversed marks = "+marks);
	}

}
