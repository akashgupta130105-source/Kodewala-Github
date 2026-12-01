package com.ExceptionHandling;

public class PaymentService {
	public double makePayment(double balance, double amount)throws InvalidPaymentExcepiton,InsufficientBalanceException {
		if(amount<=0) {
			throw new InvalidPaymentExcepiton("Invalid payment");
		}
		if(balance<amount) {
			throw new InsufficientBalanceException("Insufficient Balance");
			
		}
	System.out.println("Payment Successful");
	return balance;
	}
	

}
