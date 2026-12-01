package com.Finally;

public class FinallyPractice1 {
	public static void main(String []args) {
		int []numbers= {75, 80, 90, 65};
		try {
		System.out.println(numbers[6]);
		}catch(ArrayIndexOutOfBoundsException e) {
			System.out.println("Invalid marks index!");
			
		}finally {
			System.out.println("Student makrks processing completed.");
			
		}
		System.out.println("Application continues...");
		}

}
