package com.Exception;

public class Main {
	public static void main(String []args) {
		BankAccount bankAccount= new BankAccount(5000);
		bankAccount.withdraw(2000);
		System.out.println(bankAccount.getbalance());
	}

}
