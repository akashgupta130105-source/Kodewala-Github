package com.Finally;

public class FinallyChallenge {
	public static int test() {
		try {
			System.out.println("Try block");
			return 10;
		}finally {
			System.out.println("Finally block");
		}
	}
	public static void main(String []args) {
		int result = test();
		System.out.println("Result : "+result);
	}

}
