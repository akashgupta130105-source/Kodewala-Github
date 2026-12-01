package com.Exception;

import java.io.FileNotFoundException;


public class PaymentMgmt {
	public void doPayment(String account, int amount)throws FundTransferException{
		try{
			checkBalance(account,amount);
			}catch(NullPointerException|FileNotFoundException e) {
				throw new FundTransferException("You do not have enough balance QR"
			+"in case you have opened the account recently,"+
			"please wait for 24hrs before doing fund transfer");
			}
				
		
		}


	
		
	
private boolean checkBalance(String account,int amount)throws InsufficientBalanceException,FileNotFoundException {
	boolean checkBalanceStatus=false;
	int balance=1000;//from database
	if(amount>balance) {
		throw new InsufficientBalanceException(account+"does not have enough balance and current balance is "+balance);
		
	}else {
		checkBalanceStatus= true;
		
	}
	return checkBalanceStatus;
}
}

