package com.Exception;

public class BankingTranscation {
	public static void mian(String []args) {
		
	}
	public class ControllerLayer{
		public static void transferMoney() {
			BankRepositoryLayer service=new BankRepositoryLayer();
			
		}
	}
	public class SerivceLayer{
		public static void processTransfer() {
			
		}
	}
	public class BankRepositoryLayer{
		public static void deductAmount() {
			System.out.println("Deducting amount...");
			throw new RuntimeException("Database Filure");
		}
	}
}
