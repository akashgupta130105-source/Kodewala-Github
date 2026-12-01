package com.Exception;

public class Driver2 {
	public static void main(String []args) {
		System.out.println("Driver2.main()...StART");
		PaymentMgm paymentMgm = new PaymentMgm();
		try {
			paymentMgm.doPayment("Akash",1200);
		} catch (Exception e) {
			
			e.printStackTrace();
		}
		System.out.println("Driver2.main()..END ");
	}

}
