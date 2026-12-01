package com.Exception;

public class PaymentMgm {
	public void doPayment(String account,int amount) throws FundTransferException {
//		check the balance
		try {
		checkBalance(account,amount);
	}catch(InsufficientBalanceException1 e) {
		throw new FundTransferException("You do not have balance or" +
	" in vase you have opend the account recently");
	}
	}
	private boolean checkBalance(String account,int amount)throws InsufficientBalanceException {
		boolean checkBalanceStatus=false;
		
		int balance=1000;//database
		
		if(amount>balance) {
			
//			balance is enough
			throw new InsufficientBalanceException1(account+
					"does not have enough balance and current balance is"+balance);
		}else {
//			allow to transfer fund
			checkBalanceStatus=true;
		}
		return checkBalanceStatus;
	}
}
