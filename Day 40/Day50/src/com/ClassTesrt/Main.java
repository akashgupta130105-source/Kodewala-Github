package com.ClassTesrt;

public class Main {
	public static void main(String []args) {
		PaymentService paymentService= new PaymentService();
		try {
			paymentService.payment(1000);
		} catch (PaymentLimitExceededException e) {
			System.out.println(e.getMessage());
			
		}
		catch(IllegalArgumentException e) {
			System.out.println(e.getMessage());
		}
		
	}

}
