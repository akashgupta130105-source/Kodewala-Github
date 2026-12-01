package com.ExceptionHandling;

public class PaymentServices {
	static void validatePayment() {
		System.out.println("Validation started");
		int result=10/0;
		System.out.println("Vaidation completed");
	}
	static void proccessPayment() {
		try {
		validatePayment();
		}catch(ArithmeticException e) {
			System.out.println("Payment failed");
		}
	}
	public static void main(String []args) {
		proccessPayment();
		System.out.println("Application continues");
	}
    
}
