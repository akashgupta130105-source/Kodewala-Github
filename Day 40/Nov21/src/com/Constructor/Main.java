package com.Constructor;

public class Main {
	public static void main(String []args) {
		BankAccount bankAccount= new BankAccount("Saving");
		bankAccount.displayAccountDetails();
		BankAccount bankAccount1= new BankAccount(101, "Rahul");
		bankAccount1.displayAccountDetails();
		BankAccount bankAccount2= new BankAccount(102, "Priya", 50000, "Current");
		bankAccount1.displayAccountDetails();
	}

}
