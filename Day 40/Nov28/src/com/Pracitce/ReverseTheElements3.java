package com.Pracitce;

import java.util.ArrayList;

public class ReverseTheElements3 {
	public static void main(String []args) {
		ArrayList<Integer> nums= new ArrayList<Integer>();
		nums.add(40);
		nums.add(30);
		nums.add(50);
		nums.add(60);
		nums.add(70);
		int left=0;
		int right= nums.size()-1;
		while(left<right) {
			int temp= nums.get(left);
			nums.set(left, nums.get(right));
			nums.set(right, temp);
			left++;
			right--;
			
		}
		System.out.println("This is the reversed no = "+ nums);
		
	}

}
