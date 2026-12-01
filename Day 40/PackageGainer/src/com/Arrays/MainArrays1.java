package com.Arrays;

public class MainArrays1 {
	public static void main(String []args) {
		int []arr= {101, 102, 103, 104};
		System.out.println(arr[2]);
		System.out.println(arr[3]);
		try {
			System.out.println(arr[4]);
		}
		catch(Exception e) {
			System.out.println("in valid index or elements calling you");
			e.printStackTrace();
		}
		System.out.println(arr[1]);
		System.out.println(arr.length);
		System.out.println(arr.length-1);
		System.out.println(arr[arr.length-1]);
		
	}

}
