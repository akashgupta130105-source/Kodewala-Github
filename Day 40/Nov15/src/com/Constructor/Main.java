package com.Constructor;

public class Main {
	public static void main(String []args) {
		BankPayment bankPayment= new BankPayment("947648","Akash",-2377,"SavingAccount");
		System.out.println(bankPayment.getAccountNumber());
		System.out.println(bankPayment.getCustomerName());
		System.out.println(bankPayment.getBalance());
		System.out.println(bankPayment.getAccountType());
		
	}

}
