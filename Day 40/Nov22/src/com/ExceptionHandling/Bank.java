package com.ExceptionHandling;

public class Bank {
	
	public static void withdraw(int balance, int amount) {
		try {
		if(amount>balance) {
			throw new ArithmeticException("Insufficient balance");
		 }
		int remaining = balance-amount;
		System.out.println("Remaining balance: "+remaining);
		}catch(Exception e) {
			System.out.println("Exception caught");
		}finally {
			System.out.println("Trancrion completed");
		}
	}
	public static void main(String []args){
		withdraw(5000,7000);
	}
}
