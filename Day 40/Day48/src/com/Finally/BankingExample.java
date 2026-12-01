package com.Finally;

public class BankingExample {
	public static void main(String []args) {
		try {
			System.out.println("Transction started");
			int result=100/0;
			System.out.println("Transcation completed");
		}catch(ArithmeticException e) {
			System.out.println("Transaction failed");
			return;
		}finally {
			System.out.println("DataBase connection closed");
		}
		System.out.println("Application continues");
	}

}
