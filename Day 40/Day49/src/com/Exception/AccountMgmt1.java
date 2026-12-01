package com.Exception;

public class AccountMgmt1 {
	void openAccount(String name, String address) {
		System.out.println("AccountMgmt1.activateAccount()...START");
		activateAccount("749832759");
		
	}
	
private void activateAccount(String accNo) {
	System.out.println("AccountMgmt1.activateAccount()END");
	try {
		checkAccountStatus(null);
	} catch (Exception e) {
		
		e.printStackTrace();
	}
	
}
private boolean checkAccountStatus(String accNo)throws Exception {
	 try{
		 accNo.startsWith("SBI");
	 }catch(NullPointerException e) {
		 throw new Exception("Account number is not starting with SBI");
	 }
	 return false;
}
}
