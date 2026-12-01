package com.Exception;

public class Driver1 {
	public static void main(String []args) {
		System.out.println("Driver.main()START");
	 PaymentMgmt mgmt=new PaymentMgmt();
	 try {
		mgmt.doPayment("AFJadjh", 1200);
	} catch (FundTransferException e) {
		
		e.printStackTrace();
	}
	 System.out.println("Driver1.main()");
	}

}
