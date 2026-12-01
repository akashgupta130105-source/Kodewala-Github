package com.Pracitce;

import java.util.ArrayList;

public class ReverseTheElements2 {
	public static void main(String []args) {
		ArrayList<Integer> nums= new ArrayList<Integer>();
		nums.add(80);
		nums.add(90);
		nums.add(70);
		nums.add(60);
		nums.add(50);
		int left =0;
		int right = nums.size()-1;
		while(left<right) {
		int temp= nums.get(left);
		nums.set(left, nums.get(right));
		nums.set(right, temp);
		left++;
		right--;
		}
		System.out.println("This is a reversed order = "+ nums);
		}

}
