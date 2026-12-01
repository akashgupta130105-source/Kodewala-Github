package com.Exception;

public class ExceptionPropgation {
	public static void main(String []args) {
		try {
			method1();
		}catch(ArithmeticException e) {
			System.out.println("Exception handled in main()");
			e.printStackTrace();
			
		}
	}
	public static void method1() {
		method2();
	}
	public static void method2() {
		method3();
		
	}
	public static void method3() {
		int result=100/0;
	}
	
}

