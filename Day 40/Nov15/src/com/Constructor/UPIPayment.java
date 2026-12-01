package com.Constructor;

public class UPIPayment implements Payment{

	@Override
	public void pay(double amount) {
		System.out.println("UPIPayment.pay()"+amount);
		
	}
	

}
