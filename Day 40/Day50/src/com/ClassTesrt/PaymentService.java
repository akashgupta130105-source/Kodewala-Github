package com.ClassTesrt;

public class PaymentService {
      public double payment(double amount)throws PaymentLimitExceededException {
		if(amount<=0) {
			throw new IllegalArgumentException("Invalid payment amount");
		}
		
			
		
		if(amount>50000) {
			throw new PaymentLimitExceededException(" Payment Limit Exceed");
		}

	    System.out.println("Payment successful");
		return amount;
	}
}
