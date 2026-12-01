package com.ExceptionHandling;

public class InvalidPaymentExcepiton extends Exception{
	
	private static final long serialVersionUID = 1L;

	public InvalidPaymentExcepiton(String msg) {
		super(msg);
	}
     
}
