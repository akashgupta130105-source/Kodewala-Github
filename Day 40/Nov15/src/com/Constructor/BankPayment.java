package com.Constructor;

public class BankPayment {
	private String accountNumber;
	private String customerName;
	private double balance;
	String accountType;
	public BankPayment(String accountNumber, String customerName, double balance, String accountType) {
		super();
		this.accountNumber = accountNumber;
		this.customerName = customerName;
		this.balance = balance;
		this.accountType = accountType;
	}
	public String getAccountNumber() {
		return accountNumber;
	}
	
	public String getCustomerName() {
		return customerName;
	}
	public void setCustomerName(String customerName) {
		this.customerName = customerName;
		if(customerName==null || customerName.trim().isEmpty()) {
			throw new IllegalArgumentException("Name is not null or empty");
		}
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double amount) {
		if(amount<0) {
			throw new IllegalArgumentException("Amount is never be negative");
			
		}
		this.balance = amount;
	}
	public String getAccountType() {
		return accountType;
	}
	public void setAccountType(String accountType) {
		this.accountType = accountType;
	}
}
