package com.Exception;

public class AccountMgmt {
	
	
	

 void openAccount(String name, String address) {
		System.out.println("AccountMgmt.AccountMgmt()START");
		activateAccount("AJD783479640");
		System.out.println("AccountMgmt.AccountMgmt()END");
	}

private void activateAccount(String accNo) {
	System.out.println("AccountMgmt.activateAccount()START");
	try {
		checkAccountStatus(null);
	}catch(Exception e) {
		e.printStackTrace();
	}
	System.out.println("AccountMgmt.activateAccount()END");
}



private boolean checkAccountStatus(String accNo) throws Exception
{
	try {
		accNo.startsWith("SBI");
		
	}catch(NullPointerException e ) {
//		throw --> create new exception object and throw it to the 
		throw new Exception("Account number is not starting with SBI");
	}
	return false;
}
}
