package com.Exception;

public class BankAccount {
	private double balance;
	public BankAccount(int balance) {
	    this.balance = balance;
	}
	 public double getBalance() {
			return balance;
		}
	 public double withdraw(double amount)throws InsufficientBalanceException2   {
		 System.out.println("Withdrawal amount: "+ amount);
		 
			 if(amount<=0) {
				 throw new IllegalArgumentException("Amount must be greater than zero");
				 
			 }
			 if(amount>balance) {
			 throw new InsufficientBalanceException2("Insufficent Balance");
			 }
		  balance-= amount;
		 System.out.println("Withdrawal successful!");
		return balance; 
		 
	 }
}
