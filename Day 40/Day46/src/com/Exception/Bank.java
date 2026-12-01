package com.Exception;

public class Bank {
	
	
	
	public void payment() {
		
		
		int amount= 1000;
		
		
		try {
			
			amount=amount/0;
		}catch(ArithmeticException e){
			System.out.println("Don't divide any number with the 0");
			e.printStackTrace();
		}
		System.out.println("Bank.payment()...End");
	}

}
