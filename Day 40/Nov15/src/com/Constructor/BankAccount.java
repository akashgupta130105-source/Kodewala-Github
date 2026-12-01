package com.Constructor;

public class BankAccount {
	private final String accountnumber;
	private String customerName;
	private double balance;
	private final String accountType;
	public BankAccount(String accountnumber, String customerName, double balance, String accountType) {
         if(accountnumber==null || accountnumber.trim().isEmpty()) {
//        	 throw new IllegalArgumentException("Account number is reqired");
//        	 System.out.println("Account number is reqired");
         }
         if(customerName == null || customerName.trim().isEmpty()) {
        	 throw new IllegalArgumentException("Customer name is not null or empty");
        	 
        	 {
		super();
		this.accountnumber = accountnumber;
		this.customerName = customerName;
		this.balance = balance;
		this.accountType = accountType;
	}
	

}
