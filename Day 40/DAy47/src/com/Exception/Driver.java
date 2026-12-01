package com.Exception;

public class Driver {
	public static void main(String []args) {
		Account account= new Account();
		String accNo=null;
		account.doActivateAcc(accNo);
		
	}
}
 class Account{
	void doActivateAcc(String accNo) {
		System.out.println("Driver.Account.doActivateAcc()..Start");
		validateAccDetatils(accNo);
		
		System.out.println("Driver.Account.doActivateAcc().END");
		
	}
	    boolean isValid;
	public boolean validateAccDetatils(String accNo) {
		System.out.println("Driver.Account.validateAccDetatils()..START");
		
		try {
			boolean isValid= accNo.startsWith("SBI");
			int amount =100/0;
		}
//		catch(ArithmeticException e){
//			System.out.println("");
//			
//		}
		catch(NullPointerException e){
			System.out.println("Values is null");
			e.printStackTrace();
		}
		
		System.out.println("Driver.Account.validateAccDetatils().. END");
		
		
		return  isValid;
	}
}

