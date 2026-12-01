package com.Exception;

public class DivideWithZero {
	public static void  main(String []args) {
		 DivideWithZero divideWithZero= new DivideWithZero();
		 divideWithZero.divide();
	 }
	public void divide() {
		 int amount = 1000;
		 try {
		amount = amount/0;
		 }
		 catch (ArithmeticException e){
			 System.out.println("Any number is not able to divisibe by 0");
			 e.printStackTrace();
			 
		 }
		 
		
	}
	

}
