package com.Exception;

 class BankAccount {
private int balance;

public BankAccount(int balance) {
	super();
	this.balance = balance;
}
public int getbalance() {
	return balance;
}
public int withdraw(int amount) {
	if(amount<=0) {
		throw new IllegalArgumentException("Amount is always be positive");
	}
	else if(balance<amount) {
		throw new IllegalArgumentException("withdraw amount always less than from balance");
	}
	return balance= balance-amount;
}
}
