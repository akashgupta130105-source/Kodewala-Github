package com.Constructor;

public class BankAccount {
	int accountNumber;
	String accountHolderName;
	double balance;
	String accountType;
	
	public BankAccount( String accountType) {
		super();
		this.accountType=accountType;
	}
	public BankAccount(int accountNumber, String accountHolderName) {
		super();
		this.accountNumber = accountNumber;
		
		this.accountHolderName = accountHolderName;
		this.accountType="Saveing";
	}
	
	
	public BankAccount(int accountNumber, String accountHolderName, double balance, String accountType) {
		super();
		this.accountNumber = accountNumber;
		this.accountHolderName = accountHolderName;
		this.balance = balance;
		this.accountType = accountType;
	}
	public void displayAccountDetails(){
		System.out.println("Account Number: "+accountNumber);
		System.out.println("Account Holder: "+accountHolderName);
		System.out.println("Balance: "+balance);
		System.out.println("Account Type: "+accountType);
	}
	

}
