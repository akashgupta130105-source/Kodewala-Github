package com.Constructor;

public class CreditCard implements Payment {
	 @Override
	 public void pay(double amount) {
		System.out.println("CreditCard.pay()"+amount);
		
	 }
}
