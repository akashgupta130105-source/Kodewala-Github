package com.ClassTesrt;

public class PaymentLimitExceededException extends Exception {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	public PaymentLimitExceededException(String msg) {
	super(msg);
	}

}
