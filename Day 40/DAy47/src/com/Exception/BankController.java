package com.Exception;

public class BankController{
	public static void main(String []args) {
		try {
		BankService.transferMoney();
		}catch(RuntimeException e) {
			System.out.println("Transaction failed");
			e.printStackTrace();
		}
	}
}
class BankService{
	public static void transferMoney() {
		BankRepository.saveTransaction();
		
	}
}
class BankRepository{
	public static void saveTransaction() {
		throw new RuntimeException("Database connection failed");
	}
}

