package com.ExceptionHandling;

public class Main1 {
	public static void main(String []args) {
		PaymentService paymentService= new PaymentService();
		try {
			paymentService.makePayment(50000,2000);
		} catch (InvalidPaymentExcepiton | InsufficientBalanceException e) {
			System.out.println(e.getMessage());
			
			
			
		} 
	}

}
