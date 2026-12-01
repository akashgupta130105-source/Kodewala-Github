package com.ExceptionHandling;

public class Test {
	static int calculate() {
		try {
			System.out.println("Try block");
			return 10;
			
		}catch(Exception e) {
			System.out.println("Catch block");
			return 20;
		}finally {
			System.out.println("Finally block");
			return 30;
		}
	}
	public static void main(String []args) {
		int result= calculate();
		System.out.println("Result: " + result);
	}

}
