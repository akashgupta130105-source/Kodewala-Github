package com.Finally;

public class BankTransaction1 {
	public static int withdraw() {
		try {
			System.out.println("Transaction started");
			int balance = 1000/0; 
			return balance;
		}catch(ArithmeticException e) {
			System.out.println("Transaction failed");
			throw new RuntimeException("Payment processing error");
			
		}finally {
			System.out.println("DataBase connection closed");
		}
	}
	public static void main(String []args) {
		try {
			int result= withdraw();
            System.out.println("Balance"+ result);
		}catch(RuntimeException e) {
			System.out.println(e.getMessage());
		}
		System.out.println("Application continues");
	}

}
