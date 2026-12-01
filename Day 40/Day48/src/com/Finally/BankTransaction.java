package com.Finally;

public class BankTransaction {
	public static void main(String []args) {
		try {
			System.out.println("Database connection opened");
			System.out.println("Tranction started");
			System.out.println("Amount deducted from account A");
			int result = 10/0;
			System.out.println("Amount credited to Account B");
			
			
		}catch(ArithmeticException e) {
			System.out.println("Transaction failed");
			
		}finally {
			System.out.println("Database connection closed");
		}
		System.out.println("Appliction continues");
	}

}
