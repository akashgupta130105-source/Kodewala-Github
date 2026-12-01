package com.Exception;

public class Main2 {
	public static void main(String []args) {
		BankAccount bankAccount = new BankAccount(10000);
		System.out.println("Account balance: "+bankAccount.getBalance());
		try {
			bankAccount.withdraw(3000);
			System.out.println("Reamining balance: "+ bankAccount.getBalance());
		} catch (InsufficientBalanceException2 e) {
			System.out.println(e.getMessage());}
		catch(IllegalArgumentException e){
			System.out.println(e.getMessage());
			}
		
	}

}
