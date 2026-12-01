package com.Exception;

public class EceptionExample1 {
	public static void main(String []args) {
		System.out.println("ExceptionExample.main()-Started");
		int []arr= {1, 2, 3};
		try {
		System.out.println(arr[5]);//Accessing invalid index
		}
		catch(ArrayIndexOutOfBoundsException e){
			System.out.println("Select the index that have an element");
			e.printStackTrace();
			
		}
		System.out.println("This line won't be excute.");
		System.out.println("ExceptionExample.main()-Ended");
	}

}
