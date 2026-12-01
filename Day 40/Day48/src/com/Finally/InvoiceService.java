package com.Finally;

public class InvoiceService {
	public void genrateInvoice() {
		try {
			connect();
			String name=null;
			name.lastIndexOf("a");
			System.out.println("Genrating an invoice..");
			
		}
		catch(Exception e){
			System.out.println("Some exception");
			e.printStackTrace();
			
		}
		finally {
			
		}
		}
	
	
		private void connect() {
			System.out.println("ConnectDatabase.connect()");
		}
	
}

