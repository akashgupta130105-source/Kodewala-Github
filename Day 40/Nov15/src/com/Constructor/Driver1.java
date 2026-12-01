package com.Constructor;

public class Driver1 {
	
		
	public void doSomething() {
		System.out.println("Driver1.doSomething()..START");
		String name=null;
		int amount=100;
		try {
			
			System.out.println(name.length());
			amount=amount/0;
			}
		catch(NullPointerException e) {
			System.out.println("Name is null");
			e.printStackTrace();
		}
		catch(ArithmeticException e1) {
		
		e1.printStackTrace();
		}
		System.out.println("Driver1.doSomething()END");
		}
	
}

